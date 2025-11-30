package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
public class CancellationRefund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cancellationRefundId; // Primary Key: Unique identifier for each cancellation or refund

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Bookings booking; // Foreign Key: References the Bookings table

    @Column(nullable = false)
    @NotNull
    private LocalDate cancellationDate; // Date of cancellation

    @Column(nullable = false)
    @NotNull
    private Double refundAmount; // Amount which will get refunded

    // No-argument constructor
    public CancellationRefund() {
        super();
    }

    // All-arguments constructor
    public CancellationRefund(Long cancellationRefundId, Bookings booking, LocalDate cancellationDate, Double refundAmount) {
        this.cancellationRefundId = cancellationRefundId;
        this.booking = booking;
        this.cancellationDate = cancellationDate;
        this.refundAmount = refundAmount;
    }

    // Getters and Setters
    public Long getCancellationRefundId() {
        return cancellationRefundId;
    }

    public void setCancellationRefundId(Long cancellationRefundId) {
        this.cancellationRefundId = cancellationRefundId;
    }

    public Bookings getBooking() {
        return booking;
    }

    public void setBooking(Bookings booking) {
        this.booking = booking;
    }

    public LocalDate getCancellationDate() {
        return cancellationDate;
    }

    public void setCancellationDate(LocalDate cancellationDate) {
        this.cancellationDate = cancellationDate;
    }

    public Double getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(Double refundAmount) {
        this.refundAmount = refundAmount;
    }
}