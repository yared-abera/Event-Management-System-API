package com.example.event_management_system_api.repo;

import com.example.event_management_system_api.entities.Organizer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizerRepository extends JpaRepository<Organizer,Long> {

    Page<Organizer> findByNameContainingIgnoreCase(String name, Pageable pageable);


}
