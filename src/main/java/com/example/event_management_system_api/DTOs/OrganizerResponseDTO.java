package com.example.event_management_system_api.DTOs;

import java.util.List;

public record OrganizerResponseDTO(
        Long id,
        String name,
        String email,
        String phone,
        String companyName,
        List<String> eventTitles
) {}