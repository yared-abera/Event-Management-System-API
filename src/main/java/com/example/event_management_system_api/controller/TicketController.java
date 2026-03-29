package com.example.event_management_system_api.controller;

import com.example.event_management_system_api.DTOs.TicketResponseDTO;
import com.example.event_management_system_api.entities.Ticket;
import com.example.event_management_system_api.services.TicketService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/{id}")
    public TicketResponseDTO get(@PathVariable Long id) {
        return ticketService.getTicket(id);
    }

    @PutMapping("/{id}/cancel")
    public TicketResponseDTO cancel(@PathVariable Long id) {
        return ticketService.cancel(id);
    }

    @PutMapping("/{id}/use")
    public TicketResponseDTO use(@PathVariable Long id) {
        return ticketService.use(id);
    }
}