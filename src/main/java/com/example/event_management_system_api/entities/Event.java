package com.example.event_management_system_api.entities;

import jakarta.persistence.*;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private String location;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private int capacity;

    private Double ticketPrice;

    private String locationName;
    private Double latitude;
    private Double longitude;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "organizer_id")
    private Organizer organizer;

    @ManyToMany(mappedBy = "events")
    private List<Attendee> attendees = new ArrayList<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets = new ArrayList<>();


    public Long getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLocation() {
        return this.location;
    }

    public LocalDateTime getStartDate() {
        return this.startDate;
    }

    public LocalDateTime getEndDate() {
        return this.endDate;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public Double getTicketPrice() {
        return this.ticketPrice;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public Organizer getOrganizer() {
        return this.organizer;
    }

    public List<Attendee> getAttendees() {
        return this.attendees;
    }

    public List<Ticket> getTickets() {
        return this.tickets;
    }
}
