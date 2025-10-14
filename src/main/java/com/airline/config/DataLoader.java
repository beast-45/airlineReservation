package com.airline.config;

import com.airline.entity.Flight;
import com.airline.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public void run(String... args) throws Exception {
        // Add sample flights if none exist
        if (flightRepository.count() == 0) {
            // Flight from Delhi to Mumbai
            Flight flight1 = new Flight();
            flight1.setFlightNumber("AI101");
            flight1.setAirlineName("Air India");
            flight1.setDepartureAirport("DEL");
            flight1.setDestinationAirport("BOM");
            flight1.setDepartureTime(LocalDateTime.now().plusDays(1).withHour(10).withMinute(0));
            flight1.setArrivalTime(LocalDateTime.now().plusDays(1).withHour(12).withMinute(0));
            flight1.setEconomySeats(100);
            flight1.setBusinessSeats(20);
            flight1.setEconomyPrice(new BigDecimal("5000.00"));
            flight1.setBusinessPrice(new BigDecimal("15000.00"));
            flight1.setStatus(Flight.FlightStatus.ACTIVE);

            // Flight from Mumbai to Delhi
            Flight flight2 = new Flight();
            flight2.setFlightNumber("SG202");
            flight2.setAirlineName("SpiceJet");
            flight2.setDepartureAirport("BOM");
            flight2.setDestinationAirport("DEL");
            flight2.setDepartureTime(LocalDateTime.now().plusDays(2).withHour(14).withMinute(0));
            flight2.setArrivalTime(LocalDateTime.now().plusDays(2).withHour(16).withMinute(0));
            flight2.setEconomySeats(120);
            flight2.setBusinessSeats(25);
            flight2.setEconomyPrice(new BigDecimal("4500.00"));
            flight2.setBusinessPrice(new BigDecimal("12000.00"));
            flight2.setStatus(Flight.FlightStatus.ACTIVE);

            // Flight from Delhi to Bangalore
            Flight flight3 = new Flight();
            flight3.setFlightNumber("IG303");
            flight3.setAirlineName("IndiGo");
            flight3.setDepartureAirport("DEL");
            flight3.setDestinationAirport("BLR");
            flight3.setDepartureTime(LocalDateTime.now().plusDays(3).withHour(8).withMinute(0));
            flight3.setArrivalTime(LocalDateTime.now().plusDays(3).withHour(11).withMinute(0));
            flight3.setEconomySeats(150);
            flight3.setBusinessSeats(30);
            flight3.setEconomyPrice(new BigDecimal("6000.00"));
            flight3.setBusinessPrice(new BigDecimal("18000.00"));
            flight3.setStatus(Flight.FlightStatus.ACTIVE);

            flightRepository.save(flight1);
            flightRepository.save(flight2);
            flightRepository.save(flight3);

            System.out.println("✅ Sample flights added to database!");
        }
    }
}