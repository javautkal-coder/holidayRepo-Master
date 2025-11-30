package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Services {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId; // Primary Key: Unique identifier for each service

    @Column(nullable = false)
    @NotNull
    private String name; // Name of the service

    @Column(nullable = false)
    @NotNull
    private String description; // Description of the services

    @Column(nullable = false)
    @NotNull
    private Double price; // Price of the service

    // No-argument constructor
    public Services() {
        super();
    }

    // All-arguments constructor
    public Services(Long serviceId, String name, String description, Double price) {
        this.serviceId = serviceId;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    // Getters and Setters
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;

    }

    public void setPrice(Double price) {
        this.price = price;
    }
    public Double getPrice() {
        return price;
    }
}