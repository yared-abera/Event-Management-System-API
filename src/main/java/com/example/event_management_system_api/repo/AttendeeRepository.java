package com.example.event_management_system_api.repo;

import com.example.event_management_system_api.entities.Attendee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendeeRepository extends JpaRepository<Attendee,Long> {


}
