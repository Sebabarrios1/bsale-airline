package com.bsaleAirline.bsale.service;

import com.bsaleAirline.bsale.dto.CheckinResponseDTO;
import com.bsaleAirline.bsale.dto.CheckinResponseDTO.Data;
import com.bsaleAirline.bsale.dto.CheckinResponseDTO.PassengerDTO;
import com.andesairline.model.*;
import com.bsaleAirline.bsale.repository.*;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.ZoneOffset;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CheckinService {

    private final FlightRepository flightRepository;
    private final BoardingPassRepository boardingPassRepository;
    private final SeatRepository seatRepository;

    public CheckinService(
            FlightRepository flightRepository,
            BoardingPassRepository boardingPassRepository,
            SeatRepository seatRepository
    ) {
        this.flightRepository = flightRepository;
        this.boardingPassRepository = boardingPassRepository;
        this.seatRepository = seatRepository;
    }

    public ResponseEntity<CheckinResponseDTO> simulateCheckin(Integer flightId) {
        CheckinResponseDTO response = new CheckinResponseDTO();

        try {
            Optional<Flight> flightOpt = flightRepository.findById(flightId);
            if (!flightOpt.isPresent()) {
                response.setCode(404);
                response.setData(new Data());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            Flight flight = flightOpt.get();
            Airplane airplane = flight.getAirplane();

            // Boarding passes de este vuelo
            List<BoardingPass> boardingPasses = boardingPassRepository.findByFlight_FlightId(flightId);

            // Asientos del avión
            List<Seat> airplaneSeats = seatRepository.findByAirplane_AirplaneId(airplane.getAirplaneId());

            // Asientos ya ocupados
            Set<Integer> occupiedSeatIds = boardingPasses.stream()
                    .filter(bp -> bp.getSeat() != null)
                    .map(bp -> bp.getSeat().getSeatId())
                    .collect(Collectors.toSet());

            // Asientos libres por tipo
            Map<Integer, List<Seat>> availableSeatsByType = new HashMap<>();
            for (Seat seat : airplaneSeats) {
                if (!occupiedSeatIds.contains(seat.getSeatId())) {
                    int seatTypeId = seat.getSeatType().getSeatTypeId();
                    availableSeatsByType.computeIfAbsent(seatTypeId, k -> new ArrayList<>()).add(seat);
                }
            }

            // Agrupar boarding passes por purchaseId
            Map<Integer, List<BoardingPass>> boardingPassesByPurchase = boardingPasses.stream()
                    .collect(Collectors.groupingBy(bp -> bp.getPurchase().getPurchaseId()));

            List<PassengerDTO> passengerDTOList = new ArrayList<>();

            for (List<BoardingPass> purchaseBoardingPasses : boardingPassesByPurchase.values()) {

                // Separar menores y adultos
                List<BoardingPass> menores = new ArrayList<>();
                List<BoardingPass> adultos = new ArrayList<>();
                for (BoardingPass bp : purchaseBoardingPasses) {
                    if (bp.getPassenger().getAge() < 18) {
                        menores.add(bp);
                    } else {
                        adultos.add(bp);
                    }
                }

                List<BoardingPass> asignacionOrdenada = new ArrayList<>();
                asignacionOrdenada.addAll(adultos);
                asignacionOrdenada.addAll(menores);

                Integer seatTypeId = purchaseBoardingPasses.get(0).getSeatType().getSeatTypeId();
                List<Seat> disponibles = availableSeatsByType.getOrDefault(seatTypeId, new ArrayList<>());
                if (disponibles.size() < asignacionOrdenada.size()) {
                    response.setCode(400);
                    response.setErrors("Not enough seats of this type for purchase group");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
                }

                List<Seat> asignados = disponibles.subList(0, asignacionOrdenada.size());
                availableSeatsByType.put(seatTypeId, disponibles.subList(asignacionOrdenada.size(), disponibles.size()));

                for (int i = 0; i < asignacionOrdenada.size(); i++) {
                    BoardingPass bp = asignacionOrdenada.get(i);
                    Passenger p = bp.getPassenger();
                    Seat assignedSeat = asignados.get(i);

                    PassengerDTO dto = new PassengerDTO();
                    dto.setPassengerId(p.getPassengerId());
                    try {
                        dto.setDni(Long.valueOf(p.getDni()));
                    } catch (NumberFormatException e) {
                        dto.setDni(null);
                    }
                    dto.setName(p.getName());
                    dto.setAge(p.getAge());
                    dto.setCountry(p.getCountry());
                    dto.setBoardingPassId(bp.getBoardingPassId());
                    dto.setPurchaseId(bp.getPurchase().getPurchaseId());
                    dto.setSeatTypeId(seatTypeId);
                    dto.setSeatId(assignedSeat.getSeatId());

                    passengerDTOList.add(dto);
                }
            }

            Data data = new Data();
            data.setFlightId(flight.getFlightId());
            data.setTakeoffDateTime(flight.getTakeoffDateTime() == null ? null : flight.getTakeoffDateTime().toEpochSecond(ZoneOffset.UTC));
            data.setTakeoffAirport(flight.getTakeoffAirport());
            data.setLandingDateTime(flight.getLandingDateTime() == null ? null : flight.getLandingDateTime().toEpochSecond(ZoneOffset.UTC));
            data.setLandingAirport(flight.getLandingAirport());
            data.setAirplaneId(airplane.getAirplaneId());
            data.setPassengers(passengerDTOList);

            response.setCode(200);
            response.setData(data);
            return ResponseEntity.ok(response);

        } catch (DataAccessException | IllegalArgumentException ex) {
            response.setCode(400);
            response.setErrors("could not connect to db");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}
