package com.calendar.holiday.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.calendar.holiday.demo.model.Holiday;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {
    List<Holiday> findByCountry(String country);
    List<Holiday> findByDate(String date);
}
