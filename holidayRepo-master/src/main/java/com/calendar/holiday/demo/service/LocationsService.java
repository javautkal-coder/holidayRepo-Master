package com.calendar.holiday.demo.service;

import com.calendar.holiday.demo.model.Locations;
import com.calendar.holiday.demo.repository.LocationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationsService {

    @Autowired
    private LocationsRepository locationsRepository;

    public List<Locations> getAllLocations() {
        return locationsRepository.findAll();
    }

    public Optional<Locations> getLocationById(Long id) {
        return locationsRepository.findById(id);
    }
    public List<Locations> getLocationByCity(String cityName) {
        return locationsRepository.findByName(cityName).stream().toList();
    }

    public Locations saveLocation(Locations location) {
        return locationsRepository.save(location);
    }

    public void deleteLocation(Long id) {
        locationsRepository.deleteById(id);
    }
}