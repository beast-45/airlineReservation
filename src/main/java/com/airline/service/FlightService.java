package com.airline.service;

import com.airline.dto.FlightDTO;
import com.airline.dto.FlightSearchDTO;
import java.util.List;

public interface FlightService {
    List<FlightDTO> searchFlights(FlightSearchDTO searchDTO);
    FlightDTO getFlightById(Long flightId);
}