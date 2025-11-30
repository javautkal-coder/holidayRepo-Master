package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Reviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId; // Primary Key: Unique identifier for each review

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user; // Foreign Key: References the Users table

    @Column(nullable = false)
    private Long serviceId; // Foreign Key: References the Services table

    @Column(nullable = false)
    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating; // Rating which user gives (1 to 5)

    @Column(nullable = false)
    @NotNull
    private String comment; // Comments given by users

    // No-argument constructor
    public Reviews() {
        super();
    }

    // All-arguments constructor
    public Reviews(Long reviewId, Users user, Long serviceId, Integer rating, String comment) {
        this.reviewId = reviewId;
        this.user = user;
        this.serviceId = serviceId;
        this.rating = rating;
        this.comment = comment;
    }

    // Getters and Setters
    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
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

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}