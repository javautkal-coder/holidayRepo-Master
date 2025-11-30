package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId; // Primary Key: Unique identifier for each payment

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Bookings booking; // Foreign Key: References the Bookings table

    @Column(nullable = false)
    @NotNull
    private Double amount; // Total amount of the payment

    @Column(nullable = false)
    @NotNull
    private LocalDate paymentDate; // Date of the payment

    @Column(nullable = false)
    @NotNull
    private String paymentMethod; // Type of the payment (e.g., UPI, credit card, cash)

    // No-argument constructor
    public Payment() {
        super();
    }

    // All-arguments constructor
    public Payment(Long paymentId, Bookings booking, Double amount, LocalDate paymentDate, String paymentMethod) {
        this.paymentId = paymentId;
        this.booking = booking;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    // Getters and Setters
    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Bookings getBooking() {
        return booking;
    }

    public void setBooking(Bookings booking) {
        this.booking = booking;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}