package com.example.event_management_system_api.services;

import com.example.event_management_system_api.DTOs.EventRequestDTO;
import com.example.event_management_system_api.DTOs.EventResponseDTO;
import com.example.event_management_system_api.DTOs.LocationResponseDTO;
import com.example.event_management_system_api.entities.Event;
import com.example.event_management_system_api.entities.Organizer;
import com.example.event_management_system_api.exceptions.BadRequestException;
import com.example.event_management_system_api.exceptions.ResourceNotFoundException;
import com.example.event_management_system_api.repo.EventRepository;
import com.example.event_management_system_api.repo.OrganizerRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class EventService {

    private final EventRepository eventRepository;
    private final OrganizerRepository organizerRepository;
    private final LocationService locationService;

    // CREATE EVENT (Organizer only)
    public EventResponseDTO create(EventRequestDTO dto) {

        //  Validation: Event date must be future
        if (dto.startDate().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Event date must be in the future");
        }

        Organizer organizer = organizerRepository.findById(dto.organizerId())
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found"));

        LocationResponseDTO location = locationService.getLocation(dto.location());
        Event event = new Event();
        event.setTitle(dto.title());
        event.setDescription(dto.description());
        event.setLocation(dto.location());
        event.setStartDate(dto.startDate());
        event.setEndDate(dto.endDate());
        event.setCapacity(dto.capacity());
        event.setTicketPrice(dto.ticketPrice());
        event.setCreatedAt(LocalDateTime.now());
        event.setOrganizer(organizer);
        event.setLocationName(location.formatted());
        event.setLatitude(location.lat());
        event.setLongitude(location.lng());

        return mapToResponse(eventRepository.save(event));
    }

    // GET EVENT BY ID
    public EventResponseDTO getById(Long id) {
        return mapToResponse(
                eventRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Event not found"))
        );
    }

    // DELETE EVENT
    public void delete(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        eventRepository.delete(event);
    }

    // MAPPING
    private EventResponseDTO mapToResponse(Event event) {
        return new EventResponseDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getLocation(),
                event.getLocationName(),
                event.getLatitude(),
                event.getLongitude(),
                event.getStartDate(),
                event.getEndDate(),
                event.getCapacity(),
                event.getTicketPrice(),
                event.getCreatedAt(),
                event.getOrganizer().getName()
        );
    }
    }
