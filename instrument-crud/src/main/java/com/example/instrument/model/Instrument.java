package com.example.instrument.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "instrument")
public class Instrument {

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getConditionStatus() {
        return conditionStatus;
    }

    public void setConditionStatus(String conditionStatus) {
        this.conditionStatus = conditionStatus;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    public Instrument(Long id, String name, String type, String brand, String conditionStatus, Double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.brand = brand;
        this.conditionStatus = conditionStatus;
        this.price = price;
    }

    @Column(name = "type")
    private String type;
    @Column(name = "brand")
    private String brand;

    @Column(name = "condition_status")
    private String conditionStatus;
    @Column(name = "price")
    private Double price;

    public Instrument() {
    }
}
