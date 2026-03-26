package com.example.event_management_system_api.controller;

import com.example.event_management_system_api.DTOs.OrganizerRequestDTO;
import com.example.event_management_system_api.DTOs.OrganizerResponseDTO;
import com.example.event_management_system_api.services.OrganizerService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizers")
@RequiredArgsConstructor
public class OrganizerController {

    private final OrganizerService organizerService;

    // CREATE Organizer
    @PostMapping
    public OrganizerResponseDTO create(@RequestBody OrganizerRequestDTO dto) {
        return organizerService.create(dto);
    }

    // GET ALL (with optional search + pagination)
    @GetMapping
    public Page<OrganizerResponseDTO> getAll(
            @RequestParam(required = false) String name,
            Pageable pageable
    ) {
        return organizerService.getAll(name, pageable);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public OrganizerResponseDTO getById(@PathVariable Long id) {
        return organizerService.getById(id);
    }

    //  UPDATE
    @PutMapping("/{id}")
    public OrganizerResponseDTO update(
            @PathVariable Long id,
            @RequestBody OrganizerRequestDTO dto
    ) {
        return organizerService.update(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        organizerService.delete(id);
    }
}