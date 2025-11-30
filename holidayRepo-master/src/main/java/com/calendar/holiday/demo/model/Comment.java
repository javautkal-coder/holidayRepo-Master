package com.calendar.holiday.demo.model;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Comment {

    @Id
    @Column
    @NotNull
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*public Holiday getHoliday() {
        return holiday;
    }

    public void setHoliday(Holiday holiday) {
        this.holiday = holiday;
    }*/

    @ManyToOne
    @JoinColumn(name = "holiday_id", nullable = false)
    @JsonSetter(nulls = Nulls.AS_EMPTY, contentNulls = Nulls.AS_EMPTY)
    private Holiday holiday; // Reference to the Holiday entity

    @Column
    @NotNull
    private Long placeId; // Reference to TouristPlace

    public String getCommentDescrtiption() {
        return commentDescrtiption;
    }

    public void setCommentDescrtiption(String commentDescrtiption) {
        this.commentDescrtiption = commentDescrtiption;
    }



    @Column
    @NotNull
    private String commentDescrtiption;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlaceId() {
        return placeId;
    }

    public void setPlaceId(Long placeId) {
        this.placeId = placeId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Column
    @NotNull
    private String username;

    @Column
    @NotNull
    private String content;

    // All-arguments constructor
    /*public Comment(Long id, Holiday holiday, String commentDescription, String username, String content) {
        this.id = id;
        this.holiday = holiday;
        this.commentDescrtiption = commentDescription;
        this.username = username;
        this.content = content;
    }*/
    public Comment(Long id, String commentDescription, String username, String content) {
        this.id = id;
        //this.holiday = holiday;
        this.commentDescrtiption = commentDescription;
        this.username = username;
        this.content = content;
    }
    public Comment() {
        // Default constructor required by JPA
    }


}
