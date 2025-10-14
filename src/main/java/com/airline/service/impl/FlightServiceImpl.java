package com.airline.service.impl;

import com.airline.dto.FlightDTO;
import com.airline.dto.FlightSearchDTO;
import com.airline.entity.Flight;
import com.airline.repository.FlightRepository;
import com.airline.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightServiceImpl implements FlightService {
    
    private final FlightRepository flightRepository;
    
    @Autowired
    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }
    
    @Override
    public List<FlightDTO> searchFlights(FlightSearchDTO searchDTO) {
        // For now, return all active flights
        // We'll implement proper search logic later
        List<Flight> flights = flightRepository.findByStatus(Flight.FlightStatus.ACTIVE);
        
        return flights.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public FlightDTO getFlightById(Long flightId) {
        Flight flight = flightRepository.findById(flightId)
            .orElseThrow(() -> new RuntimeException("Flight not found"));
        
        return convertToDTO(flight);
    }
    
    private FlightDTO convertToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setAirlineName(flight.getAirlineName());
        dto.setDepartureAirport(flight.getDepartureAirport());
        dto.setDestinationAirport(flight.getDestinationAirport());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setArrivalTime(flight.getArrivalTime());
        dto.setEconomyPrice(flight.getEconomyPrice());
        dto.setBusinessPrice(flight.getBusinessPrice());
        dto.setAvailableEconomySeats(flight.getEconomySeats()); // Simplified for now
        dto.setAvailableBusinessSeats(flight.getBusinessSeats()); // Simplified for now
        
        return dto;
    }
}