package com.andesairline.model;
import com.bsaleAirline.bsale.converter.UnixToLocalDateTime;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
@Entity
@Table(name = "flight")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
  private int flightId;
  @Column(name = "takeoff_date_time")
  @Convert(converter = UnixToLocalDateTime.class)
  private LocalDateTime takeoffDateTime;
  @Column(name = "takeoff_airport")
  private String takeoffAirport;
  @Column(name = "landing_date_time")
  @Convert(converter = UnixToLocalDateTime.class)
  private LocalDateTime landingDateTime;
  @Column(name = "landing_airport")
  private String landingAirport;
    @ManyToOne
    @JoinColumn(name = "airplane_id", nullable = false)
  private Airplane airplane;
    @OneToMany(mappedBy = "flight")
  private List<BoardingPass> boardingPasses;
  
  
    public Flight(int flightId, LocalDateTime takeoffDateTime, String takeoffAirport, LocalDateTime landingDateTime, String landingAirport, Airplane airplane, List<BoardingPass> boardingPasses) {
        this.flightId = flightId;
        this.takeoffDateTime = takeoffDateTime;
        this.takeoffAirport = takeoffAirport;
        this.landingDateTime = landingDateTime;
        this.landingAirport = landingAirport;
        this.airplane = airplane;
        this.boardingPasses = boardingPasses;
    }
  
  
    public Flight() {
    }

        public int getFlightId() {
        return flightId;
    }

    public LocalDateTime getTakeoffDateTime() {
        return takeoffDateTime;
    }

    public String getTakeoffAirport() {
        return takeoffAirport;
    }

    public LocalDateTime getLandingDateTime() {
        return landingDateTime;
    }

    public String getLandingAirport() {
        return landingAirport;
    }

    public Airplane getAirplane() {
        return airplane;
    }

    public List<BoardingPass> getBoardingPasses() {
        return boardingPasses;
    }
    
        public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public void setTakeoffDateTime(LocalDateTime takeoffDateTime) {
        this.takeoffDateTime = takeoffDateTime;
    }

    public void setTakeoffAirport(String takeoffAirport) {
        this.takeoffAirport = takeoffAirport;
    }

    public void setLandingDateTime(LocalDateTime landingDateTime) {
        this.landingDateTime = landingDateTime;
    }

    public void setLandingAirport(String landingAirport) {
        this.landingAirport = landingAirport;
    }

    public void setAirplane(Airplane airplane) {
        this.airplane = airplane;
    }

    public void setBoardingPasses(List<BoardingPass> boardingPasses) {
        this.boardingPasses = boardingPasses;
    }


}
   
    

