package com.calendar.holiday.demo.service;
import com.calendar.holiday.demo.model.Services;
import com.calendar.holiday.demo.repository.ServicesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicesService {

    @Autowired
    private ServicesRepository servicesRepository;

    public List<Services> getAllServices() {
        return servicesRepository.findAll();
    }

    public Optional<Services> getServiceById(Long id) {
        return servicesRepository.findById(id);
    }

    public Services saveService(Services service) {
        return (Services) servicesRepository.save(service);
    }

    public Optional<Services> updateService(Long id, Services serviceDetails) {
        return servicesRepository.findById(id).map(existingService -> {
            Services service = (Services) existingService;
            service.setName(serviceDetails.getName());
            service.setDescription(serviceDetails.getDescription());
            service.setPrice(serviceDetails.getPrice());
            return servicesRepository.save(service);
        });
    }

    public boolean deleteService(Long id) {
        if (servicesRepository.existsById(id)) {
            servicesRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
