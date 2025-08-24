package com.bsaleAirline.bsale.repository;

import com.andesairline.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Integer> {
    List<Seat> findByAirplane_AirplaneId(int airplaneId);
}