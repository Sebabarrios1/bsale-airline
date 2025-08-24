package com.bsaleAirline.bsale.dto;

import java.util.List;

public class CheckinResponseDTO {
    private int code;
    private Data data;
    private String errors;

    // Getters and Setters
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }
    public Data getData() {
        return data;
    }
    public void setData(Data data) {
        this.data = data;
    }
    public String getErrors() {
        return errors;
    }
    public void setErrors(String errors) {
        this.errors = errors;
    }

    // Nested static Data class
    public static class Data {
        private Integer flightId;
        private Long takeoffDateTime;
        private String takeoffAirport;
        private Long landingDateTime;
        private String landingAirport;
        private Integer airplaneId;
        private List<PassengerDTO> passengers;

        // Getters and Setters
        public Integer getFlightId() {
            return flightId;
        }
        public void setFlightId(Integer flightId) {
            this.flightId = flightId;
        }
        public Long getTakeoffDateTime() {
            return takeoffDateTime;
        }
        public void setTakeoffDateTime(Long takeoffDateTime) {
            this.takeoffDateTime = takeoffDateTime;
        }
        public String getTakeoffAirport() {
            return takeoffAirport;
        }
        public void setTakeoffAirport(String takeoffAirport) {
            this.takeoffAirport = takeoffAirport;
        }
        public Long getLandingDateTime() {
            return landingDateTime;
        }
        public void setLandingDateTime(Long landingDateTime) {
            this.landingDateTime = landingDateTime;
        }
        public String getLandingAirport() {
            return landingAirport;
        }
        public void setLandingAirport(String landingAirport) {
            this.landingAirport = landingAirport;
        }
        public Integer getAirplaneId() {
            return airplaneId;
        }
        public void setAirplaneId(Integer airplaneId) {
            this.airplaneId = airplaneId;
        }
        public List<PassengerDTO> getPassengers() {
            return passengers;
        }
        public void setPassengers(List<PassengerDTO> passengers) {
            this.passengers = passengers;
        }
    }

    // Nested static PassengerDTO class
    public static class PassengerDTO {
        private Integer passengerId;
        private Long dni;
        private String name;
        private Integer age;
        private String country;
        private Integer boardingPassId;
        private Integer purchaseId;
        private Integer seatTypeId;
        private Integer seatId;

        // Getters and Setters
        public Integer getPassengerId() {
            return passengerId;
        }
        public void setPassengerId(Integer passengerId) {
            this.passengerId = passengerId;
        }
        public Long getDni() {
            return dni;
        }
        public void setDni(Long dni) {
            this.dni = dni;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        public Integer getAge() {
            return age;
        }
        public void setAge(Integer age) {
            this.age = age;
        }
        public String getCountry() {
            return country;
        }
        public void setCountry(String country) {
            this.country = country;
        }
        public Integer getBoardingPassId() {
            return boardingPassId;
        }
        public void setBoardingPassId(Integer boardingPassId) {
            this.boardingPassId = boardingPassId;
        }
        public Integer getPurchaseId() {
            return purchaseId;
        }
        public void setPurchaseId(Integer purchaseId) {
            this.purchaseId = purchaseId;
        }
        public Integer getSeatTypeId() {
            return seatTypeId;
        }
        public void setSeatTypeId(Integer seatTypeId) {
            this.seatTypeId = seatTypeId;
        }
        public Integer getSeatId() {
            return seatId;
        }
        public void setSeatId(Integer seatId) {
            this.seatId = seatId;
        }
    }
}
