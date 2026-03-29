package com.example.event_management_system_api.services;

import com.example.event_management_system_api.DTOs.OrganizerRequestDTO;
import com.example.event_management_system_api.DTOs.OrganizerResponseDTO;
import com.example.event_management_system_api.entities.Event;
import com.example.event_management_system_api.entities.Organizer;
import com.example.event_management_system_api.repo.EventRepository;
import com.example.event_management_system_api.repo.OrganizerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OrganizerService {

    private final OrganizerRepository organizerRepository;

    // CREATE The Organizer
    public OrganizerResponseDTO create(OrganizerRequestDTO dto) {

        return mapToResponse(save(dto));
    }

    //  GET ALL (with search)
    public Page<OrganizerResponseDTO> getAll(String name, Pageable pageable) {

        Page<Organizer> page = (name != null && !name.isBlank()) ?
                organizerRepository.findByNameContainingIgnoreCase(name, pageable)
                : organizerRepository.findAll(pageable);

        return page.map(this::mapToResponse);
    }

    //   GET BY ID
    public OrganizerResponseDTO getById(Long id) {
        return mapToResponse(
                organizerRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Organizer not found"))
        );
    }

    // UPDATE The Organizer
    public OrganizerResponseDTO update(Long id, OrganizerRequestDTO dto) {

        Organizer organizer = organizerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organizer not found"));

        organizer.setName(dto.name());
        organizer.setEmail(dto.email());
        organizer.setPhone(dto.phone());
        organizer.setCompanyName(dto.companyName());


        return mapToResponse(organizerRepository.save(organizer));
    }

//    Delete the organizer
    public void delete(Long id){
        organizerRepository.deleteById(id);
    }

    // SAVE (internal)
    public Organizer save(OrganizerRequestDTO dto) {

        Organizer organizer = new Organizer();
        organizer.setName(dto.name());
        organizer.setEmail(dto.email());
        organizer.setPhone(dto.phone());
        organizer.setCompanyName(dto.companyName());
        organizer.setCreatedAt(LocalDateTime.now());

        return organizerRepository.save(organizer);
    }


    // MAPPING
    private OrganizerResponseDTO mapToResponse(Organizer organizer) {
        return new OrganizerResponseDTO(
                organizer.getId(),
                organizer.getName(),
                organizer.getEmail(),
                organizer.getPhone(),
                organizer.getCompanyName(),
                organizer.getEvents()
                        .stream()
                        .map(Event::getTitle)
                        .collect(Collectors.toList())
        );
    }
}