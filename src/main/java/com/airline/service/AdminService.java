package com.airline.service;

import com.airline.dto.FlightCreateDTO;
import com.airline.dto.FlightDTO;
import java.util.List;

public interface AdminService {
    FlightDTO addFlight(FlightCreateDTO flightDTO);
    void deleteFlight(Long flightId);
    List<FlightDTO> getAllFlights();
    FlightDTO updateFlight(Long flightId, FlightCreateDTO flightDTO);
}