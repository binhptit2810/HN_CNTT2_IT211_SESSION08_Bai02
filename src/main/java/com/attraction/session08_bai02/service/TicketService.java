package com.attraction.session08_bai02.service;

import com.attraction.session08_bai02.dto.BookTicketRequest;
import com.attraction.session08_bai02.entity.Flight;
import com.attraction.session08_bai02.entity.Ticket;
import com.attraction.session08_bai02.repository.FlightRepository;
import com.attraction.session08_bai02.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    public TicketService(TicketRepository ticketRepository, FlightRepository flightRepository) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
    }

    @Transactional
    public Ticket bookTicket(BookTicketRequest request) {
        // Validate empty passenger name at controller level
        if (request.getPassengerName() == null || request.getPassengerName().isEmpty()) {
            throw new RuntimeException("Passenger name cannot be empty");
        }

        // Find flight by flight number
        Flight flight = flightRepository.findByFlightNumber(request.getFlightNumber())
                .orElseThrow(() -> new RuntimeException("Flight not found: " + request.getFlightNumber()));

        // Check available seats
        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats on flight: " + request.getFlightNumber());
        }

        // Create new ticket with BOOKED status
        Ticket ticket = new Ticket();
        ticket.setPassengerName(request.getPassengerName());
        ticket.setFlightId(flight.getId());
        ticket.setStatus("BOOKED");

        // Save ticket
        Ticket savedTicket = ticketRepository.save(ticket);

        // Decrease available seats
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        return savedTicket;
    }

    @Transactional
    public void cancelTicket(Long ticketId) {
        // Find ticket by ID and BOOKED status
        Ticket ticket = ticketRepository.findByIdAndStatus(ticketId, "BOOKED")
                .orElseThrow(() -> new RuntimeException("Ticket not found or already canceled: " + ticketId));

        // Update ticket status to CANCELED
        ticket.setStatus("CANCELED");
        ticketRepository.save(ticket);

        // Increase available seats
        Flight flight = flightRepository.findById(ticket.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        flight.setAvailableSeats(flight.getAvailableSeats() + 1);
        flightRepository.save(flight);
    }
}

