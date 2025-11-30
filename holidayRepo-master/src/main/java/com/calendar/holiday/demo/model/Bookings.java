package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
public class Bookings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId; // Primary Key: Unique identifier for each booking

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user; // Foreign Key: References the Users table

    @Column(nullable = false)
    private Long serviceId; // Foreign Key: References the Services table

    @Column(nullable = false)
    private LocalDate date; // Date of the booking

    @Column(nullable = false)
    private String status; // Status of booking: confirmed, pending, or cancelled

    // No-argument constructor
    public Bookings() {
        super();
    }

    // All-arguments constructor
    public Bookings(Long bookingId, Users user, Long serviceId, LocalDate date, String status) {
        this.bookingId = bookingId;
        this.user = user;
        this.serviceId = serviceId;
        this.date = date;
        this.status = status;
    }

    // Getters and Setters
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}