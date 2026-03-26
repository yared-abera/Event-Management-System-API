package com.example.event_management_system_api.repo;

import com.example.event_management_system_api.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket,Long> {

}
