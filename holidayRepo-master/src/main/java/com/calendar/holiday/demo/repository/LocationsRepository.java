package com.calendar.holiday.demo.repository;

import com.calendar.holiday.demo.model.Locations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationsRepository extends JpaRepository<Locations, Long> {
   List<Locations> findByName(String cityName);
}