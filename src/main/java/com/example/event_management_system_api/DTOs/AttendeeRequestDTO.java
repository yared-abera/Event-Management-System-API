package com.example.event_management_system_api.DTOs;

import java.util.List;

public record AttendeeRequestDTO(
          String name,
          String email,
          String phone,
          List<Long> eventIds

){
}
