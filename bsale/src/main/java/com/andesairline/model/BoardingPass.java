package com.andesairline.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
@Entity
@Table(name = "boarding_pass")
public class BoardingPass {
       @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "boarding_pass_id")

    private int boardingPassId;
    @ManyToOne
    @JoinColumn(name = "purchase_id", nullable = false)
    private Purchase purchase;
    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;
    @ManyToOne
    @JoinColumn(name = "seat_type_id", nullable = false)
    private SeatType seatType;
     @ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;
     @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    public BoardingPass(int boardingPassId, Purchase purchase, Passenger passenger, SeatType seatType, Seat seat, Flight flight) {
        this.boardingPassId = boardingPassId;
        this.purchase = purchase;
        this.passenger = passenger;
        this.seatType = seatType;
        this.seat = seat;
        this.flight = flight;
    }

    public BoardingPass() {
    }
    

    public int getBoardingPassId() {
        return boardingPassId;
    }

    public Purchase getPurchase() {
        return purchase;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public Seat getSeat() {
        return seat;
    }

    public Flight getFlight() {
        return flight;
    }
    
    
    public void setBoardingPassId(int boardingPassId) {
        this.boardingPassId = boardingPassId;
    }

    public void setPurchase(Purchase purchase) {
        this.purchase = purchase;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }


    
}
