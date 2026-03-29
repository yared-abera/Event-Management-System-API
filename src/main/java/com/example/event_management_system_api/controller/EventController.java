package com.example.event_management_system_api.controller;

import com.example.event_management_system_api.DTOs.EventRequestDTO;
import com.example.event_management_system_api.DTOs.EventResponseDTO;
import com.example.event_management_system_api.services.EventService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // CREATE EVENT (Organizer only)
    @PostMapping
    public EventResponseDTO create(
            @RequestBody EventRequestDTO dto,
            @RequestHeader("ROLE") String role
    ) {
        if (!"ORGANIZER".equals(role)) {
            throw new RuntimeException("Only organizers can create events");
        }

        return eventService.create(dto);
    }

    // GET EVENT
    @GetMapping("/{id}")
    public EventResponseDTO getById(@PathVariable Long id) {
        return eventService.getById(id);
    }

    // DELETE EVENT
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        eventService.delete(id);
    }
}