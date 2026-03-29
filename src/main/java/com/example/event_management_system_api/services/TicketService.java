package com.example.event_management_system_api.services;

import com.example.event_management_system_api.DTOs.TicketResponseDTO;
import com.example.event_management_system_api.entities.Ticket;
import com.example.event_management_system_api.exceptions.*;
import com.example.event_management_system_api.repo.TicketRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketResponseDTO getTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));

        return mapToResponse(ticket);
    }

    public TicketResponseDTO cancel(Long id) {
        Ticket ticket =  getTicketEntity(id);
        ticket.setStatus("CANCELLED");
        return mapToResponse(ticketRepository.save(ticket));
    }

    public TicketResponseDTO use(Long id) {
        Ticket ticket = getTicketEntity(id);

        if (!"BOOKED".equals(ticket.getStatus())) {
            throw new BadRequestException("Ticket cannot be used");
        }

        ticket.setStatus("USED");
        return mapToResponse(ticketRepository.save(ticket));
    }

    private Ticket getTicketEntity(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found"));
    }

    //mapping
    private TicketResponseDTO mapToResponse(Ticket ticket) {
        return TicketResponseDTO.builder()
                .id(ticket.getId())
                .ticketCode(ticket.getTicketCode())
                .purchaseDate(ticket.getPurchaseDate())
                .status(ticket.getStatus())
                .price(ticket.getPrice())
                .attendeeId(
                        ticket.getAttendee() != null ? ticket.getAttendee().getId() : null
                )
                .build();
    }
}