package com.attraction.session08_bai02.aspect;

import com.attraction.session08_bai02.entity.Ticket;
import com.attraction.session08_bai02.repository.TicketRepository;
import com.attraction.session08_bai02.repository.FlightRepository;
import com.attraction.session08_bai02.entity.Flight;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.Duration;

@Aspect
@Component
public class BusinessRuleEnforcementAspect {
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    public BusinessRuleEnforcementAspect(TicketRepository ticketRepository, FlightRepository flightRepository) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
    }

    /**
     * Aspect @Before to enforce business rule:
     * Cannot cancel ticket if departure time is less than 24 hours away
     */
    @Before("execution(* com.attraction.session08_bai02.service.TicketService.cancelTicket(..))")
    public void checkCancellationTime(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        if (args.length > 0 && args[0] instanceof Long) {
            Long ticketId = (Long) args[0];

            // Get ticket by ID
            Ticket ticket = ticketRepository.findById(ticketId)
                    .orElseThrow(() -> new RuntimeException("Ticket not found: " + ticketId));

            // Get flight information
            Flight flight = flightRepository.findById(ticket.getFlightId())
                    .orElseThrow(() -> new RuntimeException("Flight not found"));

            // Check if departure time is less than 24 hours away
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime departureTime = flight.getDepartureTime();

            long hoursBetween = Duration.between(now, departureTime).toHours();

            if (hoursBetween < 24) {
                throw new RuntimeException(
                        "Cannot cancel ticket. Flight departs in less than 24 hours. Hours remaining: " + hoursBetween
                );
            }
        }
    }
}

