package com.attraction.session08_bai02.config;

import com.attraction.session08_bai02.entity.Flight;
import com.attraction.session08_bai02.repository.FlightRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    private final FlightRepository flightRepository;

    public DataInitializer(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample flights if they don't exist
        if (flightRepository.findByFlightNumber("VN123").isEmpty()) {
            Flight flight1 = new Flight();
            flight1.setFlightNumber("VN123");
            flight1.setDepartureTime(LocalDateTime.now().plusDays(2)); // 2 days from now
            flight1.setAvailableSeats(10);
            flightRepository.save(flight1);

            Flight flight2 = new Flight();
            flight2.setFlightNumber("VN456");
            flight2.setDepartureTime(LocalDateTime.now().plusDays(5)); // 5 days from now
            flight2.setAvailableSeats(15);
            flightRepository.save(flight2);

            Flight flight3 = new Flight();
            flight3.setFlightNumber("VN789");
            flight3.setDepartureTime(LocalDateTime.now().plusHours(12)); // 12 hours from now
            flight3.setAvailableSeats(5);
            flightRepository.save(flight3);

            System.out.println("Sample flights initialized");
        }
    }
}

