package com.andesairline.model;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
@Entity
@Table(name = "seat")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private int seatId;
    @Column(name = "seat_column")
    private String seatColumn;
    @Column(name = "seat_row")
    private int seatRow;
    @ManyToOne
    @JoinColumn(name = "seat_type_id", nullable = false)
    private SeatType seatType;
    @ManyToOne
    @JoinColumn(name = "airplane_id", nullable = false)
    private Airplane airplane;
    @OneToMany(mappedBy = "seat")
    private List<BoardingPass> boardingPasses;
    
    public Seat(int seatId, String seatColumn, int seatRow, SeatType seatType, Airplane airplane, List<BoardingPass> boardingPasses) {
        this.seatId = seatId;
        this.seatColumn = seatColumn;
        this.seatRow = seatRow;
        this.seatType = seatType;
        this.airplane = airplane;
        this.boardingPasses = boardingPasses;
    }
    
    public Seat() {
    }

    
    public int getSeatId() {
        return seatId;
    }

    public String getSeatColumn() {
        return seatColumn;
    }

    public int getSeatRow() {
        return seatRow;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public Airplane getAirplane() {
        return airplane;
    }

    public List<BoardingPass> getBoardingPasses() {
        return boardingPasses;
    }

        public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public void setSeatColumn(String seatColumn) {
        this.seatColumn = seatColumn;
    }

    public void setSeatRow(int seatRow) {
        this.seatRow = seatRow;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public void setAirplane(Airplane airplane) {
        this.airplane = airplane;
    }

    public void setBoardingPasses(List<BoardingPass> boardingPasses) {
        this.boardingPasses = boardingPasses;
    }

}

    

