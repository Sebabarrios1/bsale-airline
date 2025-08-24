package com.bsaleAirline.bsale.repository;

import com.andesairline.model.BoardingPass;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardingPassRepository extends JpaRepository<BoardingPass, Integer> {
    List<BoardingPass> findByFlight_FlightId(int flightId);
}