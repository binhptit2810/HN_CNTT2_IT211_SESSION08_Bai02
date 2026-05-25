package com.attraction.session08_bai02.controller;

import com.attraction.session08_bai02.dto.BookTicketRequest;
import com.attraction.session08_bai02.entity.Ticket;
import com.attraction.session08_bai02.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/book")
    public ResponseEntity<Ticket> bookTicket(@RequestBody BookTicketRequest request) {
        // Validate empty passenger name at controller level
        if (request.getPassengerName() == null || request.getPassengerName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            Ticket ticket = ticketService.bookTicket(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<String> cancelTicket(@PathVariable Long ticketId) {
        try {
            ticketService.cancelTicket(ticketId);
            return ResponseEntity.ok("Ticket canceled successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}

