package com.example.event_management_system_api.repo;

import com.example.event_management_system_api.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Long>{

}
