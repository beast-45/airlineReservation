package com.airline.controller;

import com.airline.dto.FlightCreateDTO;
import com.airline.dto.FlightDTO;
import com.airline.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/flights")
    public ResponseEntity<?> addFlight(@RequestBody FlightCreateDTO flightDTO) {
        try {
            FlightDTO newFlight = adminService.addFlight(flightDTO);
            return ResponseEntity.ok(newFlight);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/flights/{flightId}")
    public ResponseEntity<?> deleteFlight(@PathVariable Long flightId) {
        try {
            adminService.deleteFlight(flightId);
            return ResponseEntity.ok("Flight deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/flights")
    public List<FlightDTO> getAllFlights() {
        return adminService.getAllFlights();
    }

    @PutMapping("/flights/{flightId}")
    public ResponseEntity<?> updateFlight(@PathVariable Long flightId, 
                                        @RequestBody FlightCreateDTO flightDTO) {
        try {
            FlightDTO updatedFlight = adminService.updateFlight(flightId, flightDTO);
            return ResponseEntity.ok(updatedFlight);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Admin API is working!";
    }
}