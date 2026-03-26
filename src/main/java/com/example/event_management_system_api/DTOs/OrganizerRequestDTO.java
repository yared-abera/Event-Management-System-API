package com.example.event_management_system_api.DTOs;



public record OrganizerRequestDTO(
        String name,
        String email,
        String phone,
        String companyName
) {}