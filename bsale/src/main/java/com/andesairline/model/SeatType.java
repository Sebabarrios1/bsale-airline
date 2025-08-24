package com.andesairline.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import java.util.List;
@Entity
@Table(name = "seat_type")

public class SeatType {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_type_id")

    private int seatTypeId;


    private String name;
@OneToMany(mappedBy = "seatType")
    private List<Seat> seats;
@OneToMany(mappedBy = "seatType")
    private List<BoardingPass> boardingPasses;
    
       public SeatType(int seatTypeId, String name, List<Seat> seats, List<BoardingPass> boardingPasses) {
        this.seatTypeId = seatTypeId;
        this.name = name;
        this.seats = seats;
        this.boardingPasses = boardingPasses;
    }

    
    public int getSeatTypeId() {
        return seatTypeId;
    }

    public String getName() {
        return name;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<BoardingPass> getBoardingPasses() {
        return boardingPasses;
    }
    
    public void setSeatTypeId(int seatTypeId) {
        this.seatTypeId = seatTypeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
    
    public void setBoardingPasses(List<BoardingPass> boardingPasses) {
        this.boardingPasses = boardingPasses;
    }

}
    

