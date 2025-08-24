package com.bsaleAirline.bsale.repository;

import com.andesairline.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
    // Puedes agregar métodos personalizados si necesitas más adelante
}