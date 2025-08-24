package com.bsaleAirline.bsale.repository;

import com.andesairline.model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {
    Optional<Passenger> findByDni(String dni);
}
