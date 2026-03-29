package com.example.event_management_system_api.DTOs;

import java.time.LocalDateTime;

public record EventResponseDTO(
        Long id,
        String title,
        String description,
        String location,
        LocalDateTime startDate,
        LocalDateTime endDate,
        int capacity,
        Double ticketPrice,
        LocalDateTime createdAt,
        String organizerName
) {
}
