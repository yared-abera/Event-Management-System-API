package com.example.event_management_system_api.DTOs;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TicketResponseDTO(

        Long id,
        String ticketCode,
        LocalDateTime purchaseDate,
        String status,
        Double price,
        Long attendeeId
){


}