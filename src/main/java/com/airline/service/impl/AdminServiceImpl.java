package com.airline.service.impl;

import com.airline.dto.FlightCreateDTO;
import com.airline.dto.FlightDTO;
import com.airline.entity.Flight;
import com.airline.repository.FlightRepository;
import com.airline.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final FlightRepository flightRepository;

    @Autowired
    public AdminServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public FlightDTO addFlight(FlightCreateDTO flightDTO) {
        // Check if flight number already exists
        if (flightRepository.findByFlightNumber(flightDTO.getFlightNumber()).isPresent()) {
            throw new RuntimeException("Flight number already exists");
        }

        Flight flight = new Flight();
        flight.setFlightNumber(flightDTO.getFlightNumber());
        flight.setAirlineName(flightDTO.getAirlineName());
        flight.setDepartureAirport(flightDTO.getDepartureAirport().toUpperCase());
        flight.setDestinationAirport(flightDTO.getDestinationAirport().toUpperCase());
        flight.setDepartureTime(flightDTO.getDepartureTime());
        flight.setArrivalTime(flightDTO.getArrivalTime());
        flight.setEconomySeats(flightDTO.getEconomySeats());
        flight.setBusinessSeats(flightDTO.getBusinessSeats());
        flight.setEconomyPrice(flightDTO.getEconomyPrice());
        flight.setBusinessPrice(flightDTO.getBusinessPrice());
        flight.setStatus(Flight.FlightStatus.ACTIVE);

        Flight savedFlight = flightRepository.save(flight);
        return convertToFlightDTO(savedFlight);
    }

    @Override
    public void deleteFlight(Long flightId) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        
        // Instead of deleting, mark as cancelled
        flight.setStatus(Flight.FlightStatus.CANCELLED);
        flightRepository.save(flight);
    }

    @Override
    public List<FlightDTO> getAllFlights() {
        return flightRepository.findAll().stream()
                .map(this::convertToFlightDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FlightDTO updateFlight(Long flightId, FlightCreateDTO flightDTO) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        flight.setFlightNumber(flightDTO.getFlightNumber());
        flight.setAirlineName(flightDTO.getAirlineName());
        flight.setDepartureAirport(flightDTO.getDepartureAirport());
        flight.setDestinationAirport(flightDTO.getDestinationAirport());
        flight.setDepartureTime(flightDTO.getDepartureTime());
        flight.setArrivalTime(flightDTO.getArrivalTime());
        flight.setEconomySeats(flightDTO.getEconomySeats());
        flight.setBusinessSeats(flightDTO.getBusinessSeats());
        flight.setEconomyPrice(flightDTO.getEconomyPrice());
        flight.setBusinessPrice(flightDTO.getBusinessPrice());

        Flight updatedFlight = flightRepository.save(flight);
        return convertToFlightDTO(updatedFlight);
    }

    private FlightDTO convertToFlightDTO(Flight flight) {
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
        dto.setAvailableEconomySeats(flight.getEconomySeats());
        dto.setAvailableBusinessSeats(flight.getBusinessSeats());
        return dto;
    }
}