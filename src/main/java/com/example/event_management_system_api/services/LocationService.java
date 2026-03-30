package com.example.event_management_system_api.services;

import com.example.event_management_system_api.DTOs.LocationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final RestTemplate restTemplate;

    @Value("${location.api.key}")
    private String apiKey;

    public LocationResponseDTO getLocation(String locationName) {

        String url = "https://api.opencagedata.com/geocode/v1/json?q="
                + locationName + "&key=" + apiKey;

        Map response = restTemplate.getForObject(url, Map.class);

        // extract data
        List results = (List) response.get("results");

        if (results.isEmpty()) {
            throw new RuntimeException("Location not found");
        }

        Map firstResult = (Map) results.get(0);
        Map geometry = (Map) firstResult.get("geometry");

        double lat = (double) geometry.get("lat");
        double lng = (double) geometry.get("lng");

        String formatted = (String) firstResult.get("formatted");

        return new LocationResponseDTO(lat, lng, formatted);
    }
}