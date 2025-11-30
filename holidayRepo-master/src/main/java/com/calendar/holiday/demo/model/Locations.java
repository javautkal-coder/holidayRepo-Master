package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Locations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId; // Primary Key: Unique identifier for each location

    @Column(nullable = false)
    @NotNull
    private String name; // Name of the location

    @Column(nullable = false)
    @NotNull
    private String address; // Address of the location

    @Column(nullable = false)
    @NotNull
    private String city; // City of the location

    @Column(nullable = false)
    @NotNull(message = "Country cannot be null")
    private String country; // Country of the location

    // No-argument constructor
    public Locations() {
        super();
    }

    // All-arguments constructor
    public Locations(Long locationId, String name, String address, String city, String country) {
        this.locationId = locationId;
        this.name = name;
        this.address = address;
        this.city = city;
        this.country = country;
    }

    // Getters and Setters

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
        public void setAddress(String address) {
            this.address = address;
        }


public String getCity() {
    return city;
}

public void setCity(String city) {
    this.city = city;
}

public String getCountry() {
    return country;
}

public void setCountry(String country) {
        this.country = country;
}
}