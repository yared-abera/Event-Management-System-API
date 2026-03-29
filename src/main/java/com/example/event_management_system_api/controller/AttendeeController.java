package com.example.event_management_system_api.controller;

import com.example.event_management_system_api.DTOs.AttendeeRequestDTO;
import com.example.event_management_system_api.DTOs.AttendeeResponseDTO;
import com.example.event_management_system_api.services.AttendeeService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendees")
@RequiredArgsConstructor
public class AttendeeController {

    private final AttendeeService attendeeService;

    @PostMapping("/register")
    public AttendeeResponseDTO register(@RequestBody AttendeeRequestDTO dto) {

        return attendeeService.register(dto);
    }
}