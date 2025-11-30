package com.calendar.holiday.demo.repository;

import com.calendar.holiday.demo.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewsRepository extends JpaRepository<Reviews, Long> {
}
