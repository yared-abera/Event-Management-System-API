package com.example.event_management_system_api.services;

import com.example.event_management_system_api.DTOs.AttendeeRequestDTO;
import com.example.event_management_system_api.DTOs.AttendeeResponseDTO;
import com.example.event_management_system_api.entities.*;
import com.example.event_management_system_api.exceptions.*;
import com.example.event_management_system_api.repo.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AttendeeService {

    private final AttendeeRepository attendeeRepository;
    private final EventRepository eventRepository;

    // REGISTER FOR EVENTS
    public AttendeeResponseDTO register(AttendeeRequestDTO dto) {

        Attendee attendee = new Attendee();
        attendee.setName(dto.name());
        attendee.setEmail(dto.email());
        attendee.setPhone(dto.phone());
        attendee.setRegisteredAt(LocalDateTime.now());

        List<Event> events = eventRepository.findAllById(dto.eventIds());

        for (Event event : events) {
            if (event.getAttendees().size() >= event.getCapacity()) {
                throw new BadRequestException("Event capacity is full");
            }
        }

        attendee.setEvents(events);

        // Create Ticket
        Ticket ticket = new Ticket();
        ticket.setTicketCode("TICKET-" + System.currentTimeMillis());
        ticket.setPurchaseDate(LocalDateTime.now());
        ticket.setStatus("BOOKED");

        if (!events.isEmpty()) {
            ticket.setPrice(events.get(0).getTicketPrice());
        }

        attendee.setTicket(ticket);

        return new AttendeeResponseDTO(
                attendeeRepository.save(attendee).getId(),
                attendee.getName(),
                attendee.getEmail()
        );
    }
}