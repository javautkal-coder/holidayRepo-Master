package com.calendar.holiday.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId; // Primary Key: Unique identifier for each user

    @Column(nullable = false, unique = true)
    @NotNull
    private String username; // Add this field
    @Column
    @NotNull
    private String password; // Add this field
    @Column
    @NotNull
    private String name; // Name of the user

    @Column(unique = true)
    @NotNull
    @Email
    private String email; // Email of the user

    @Column
    @NotNull
    private String phone; // Contact details of the user

    // No-argument constructor
    public Users() {
        super();
    }

    // All-arguments constructor
    public Users(Long userId, String name, String email, String phone,String username,String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }


    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}