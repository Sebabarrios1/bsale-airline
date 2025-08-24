package com.andesairline.model;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
@Entity
@Table(name = "airplane")
public class Airplane {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "airplane_id")
    private int airplaneId;
    private String name;
    @OneToMany(mappedBy = "airplane")
    private List<Seat> seats;
    @OneToMany(mappedBy = "airplane")
    private List<Flight> flights;
    
    public Airplane(int airplaneId, String name, List<Seat> seats, List<Flight> flights) {
        this.airplaneId = airplaneId;
        this.name = name;
        this.seats = seats;
        this.flights = flights;
    }
    
    public Airplane() {
    }

    public int getAirplaneId() {
        return airplaneId;
    }

    public String getName() {
        return name;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Flight> getFlights() {
        return flights;
    }
    
    public void setAirplaneId(int airplaneId) {
        this.airplaneId = airplaneId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    
}


