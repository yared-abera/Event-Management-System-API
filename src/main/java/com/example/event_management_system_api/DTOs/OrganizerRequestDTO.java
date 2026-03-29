package com.example.event_management_system_api.DTOs;

import jakarta.validation.constraints.*;

public record OrganizerRequestDTO(
        @NotBlank(message = "Name cannot be blank")
        String name,
        String email,
        String phone,
        String companyName
) {}