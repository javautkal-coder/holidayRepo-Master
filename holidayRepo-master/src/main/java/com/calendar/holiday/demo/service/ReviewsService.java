package com.calendar.holiday.demo.service;

import com.calendar.holiday.demo.model.Reviews;
import com.calendar.holiday.demo.repository.ReviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewsService {

    @Autowired
    private ReviewsRepository reviewsRepository;

    public List<Reviews> getAllReviews() {
        return reviewsRepository.findAll();
    }

    public Optional<Reviews> getReviewById(Long reviewId) {
        return reviewsRepository.findById(reviewId);
    }

    public Reviews addReview(Reviews review) {
        return reviewsRepository.save(review);
    }

    public Reviews updateReview(Long reviewId, Reviews updatedReview) {
        return reviewsRepository.findById(reviewId).map(review -> {
            review.setRating(updatedReview.getRating());
            review.setComment(updatedReview.getComment());
            review.setServiceId(updatedReview.getServiceId());
            review.setUser(updatedReview.getUser());
            return reviewsRepository.save(review);
        }).orElseThrow(() -> new RuntimeException("Review not found with id " + reviewId));
    }

    public void deleteReview(Long reviewId) {
        reviewsRepository.deleteById(reviewId);
    }
}
