package com.example.event_management_system_api.entities;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
@Entity
@Getter
@Setter

public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticketCode; // unique

    private LocalDateTime purchaseDate;

    private String status; // BOOKED, CANCELLED, USED

    private Double price;

    @OneToOne(mappedBy = "ticket")
    private Attendee attendee;

    @ManyToOne
    @JoinColumn(name="event_id")
    private Event event;

}
