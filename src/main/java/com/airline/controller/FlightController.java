package com.airline.controller;

import com.airline.dto.FlightDTO;
import com.airline.dto.FlightSearchDTO;
import com.airline.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {
    
    private final FlightService flightService;
    
    @Autowired
    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }
    
    @PostMapping("/search")
    public List<FlightDTO> searchFlights(@RequestBody FlightSearchDTO searchDTO) {
        return flightService.searchFlights(searchDTO);
    }
    
    @GetMapping("/{id}")
    public FlightDTO getFlight(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }
    
    @GetMapping("/test")
    public String test() {
        return "Flight API is working!";
    }
}