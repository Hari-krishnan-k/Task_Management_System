package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "wagon")
public class Wagon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wagonId;

    private String wagonNumber;
    private Double weight;
    private String status; // UNDERLOADED, BALANCED, OVERLOADED

    public Wagon() {}

    public Wagon(String wagonNumber, Double weight, String status) {
        this.wagonNumber = wagonNumber;
        this.weight = weight;
        this.status = status;
    }

    public Long getWagonId() {
        return wagonId;
    }

    public String getWagonNumber() {
        return wagonNumber;
    }

    public void setWagonNumber(String wagonNumber) {
        this.wagonNumber = wagonNumber;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
