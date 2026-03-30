package com.example.event_management_system_api.DTOs;

public record LocationResponseDTO(
        double lat,
        double lng,
        String formatted
) {}

