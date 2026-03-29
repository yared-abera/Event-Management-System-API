package com.example.event_management_system_api;

import com.example.event_management_system_api.entities.Attendee;
import com.example.event_management_system_api.entities.Ticket;
import com.example.event_management_system_api.repo.AttendeeRepository;
import com.example.event_management_system_api.repo.EventRepository;
import com.example.event_management_system_api.repo.OrganizerRepository;
import com.example.event_management_system_api.repo.TicketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.HashSet;
import java.util.List;

@SpringBootApplication
public class EventManagementSystemApiApplication {

    public static void main(String[] args) {

        SpringApplication.run(EventManagementSystemApiApplication.class, args);
    }

}
