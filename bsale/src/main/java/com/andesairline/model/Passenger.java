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
@Table(name = "passenger")
public class Passenger {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "passenger_id")

    private int passengerId;

    private int age;
    private String dni; 
    private String name;
    private String country;
    
    @OneToMany(mappedBy = "passenger")
    private List<BoardingPass> boardingPasses;
    
    
    public Passenger(int passengerId, int age, String dni, String name, String country, List<BoardingPass> boardingPasses) {
        this.passengerId = passengerId;
        this.age = age;
        this.dni = dni;
        this.name = name;
        this.country = country;
        this.boardingPasses = boardingPasses;
    }
    
    
    public Passenger() {
    }


    public int getPassengerId() {
        return passengerId;
    }

    public int getAge() {
        return age;
    }

    public String getDni() {
        return dni;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public List<BoardingPass> getBoardingPasses() {
        return boardingPasses;
    }
    
    
    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setBoardingPasses(List<BoardingPass> boardingPasses) {
        this.boardingPasses = boardingPasses;
    }


}