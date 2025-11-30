package com.calendar.holiday.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleMapsService {

    RestTemplate restTemplate ;
    @Value("${google.maps.api.key}")
    private String apiKey;


    public GoogleMapsService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    public String getTrackLocation(String origin, String destination){
        String googleMapsApiUrl = "https://maps.googleapis.com/maps/api/directions/json?origin=" + origin +
                "&destination=" + destination + "&key=" + apiKey; //"https://maps.googleapis.com/maps/api/geocode/json?address=" + address + "&key=" + apiKey;
        return restTemplate.getForObject(googleMapsApiUrl, String.class);

        }
}
