package com.example.instrument.dto;

import lombok.Data;


public class InstrumentDTO {
    private Long id;

    public InstrumentDTO() {
    }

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

    private String name;


    public InstrumentDTO(Long id, String name, String type, String brand, String conditionStatus, Double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.brand = brand;
        this.conditionStatus = conditionStatus;
        this.price = price;
    }

    private String type;
    private String brand;
    private String conditionStatus;
    private Double price;

}
