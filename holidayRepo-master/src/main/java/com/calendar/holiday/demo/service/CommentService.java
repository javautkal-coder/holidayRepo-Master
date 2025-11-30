package com.calendar.holiday.demo.service;

import com.calendar.holiday.demo.model.Comment;
import com.calendar.holiday.demo.model.Holiday;
import com.calendar.holiday.demo.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


    @Service
    public class CommentService {
        @Autowired
        private CommentRepository repository;

        public List<Comment> getCommentsByPlaceId(Long placeId) {
            return repository.findByPlaceId(placeId);
        }

        public Comment addComment(Comment comment) {
            /*if (comment.getHoliday() != null && comment.getHoliday().getId() != null) {
                Holiday holiday = holidayRepository.findById(comment.getHoliday().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Holiday not found"));
                comment.setHoliday(holiday);
            }*/

            return repository.save(comment);
        }
    }


