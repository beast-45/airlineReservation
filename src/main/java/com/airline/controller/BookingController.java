package com.airline.controller;

import com.airline.dto.BookingRequestDTO;
import com.airline.dto.BookingResponseDTO;
import com.airline.service.BookingService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createBooking(@RequestBody BookingRequestDTO bookingRequest,
                                         @RequestParam Long userId) {
        try {
            BookingResponseDTO booking = bookingService.createBooking(bookingRequest, userId);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId,
                                         @RequestParam Long userId) {
        try {
            BookingResponseDTO cancelledBooking = bookingService.cancelBooking(bookingId, userId);
            return ResponseEntity.ok(cancelledBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{bookingReference}")
    public ResponseEntity<?> getBooking(@PathVariable String bookingReference) {
        try {
            BookingResponseDTO booking = bookingService.getBookingByReference(bookingReference);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Booking API is working!";
    }
    
    //bookings of a particular user
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserBookings(@PathVariable Long userId) {
        try {
            List<BookingResponseDTO> bookings = bookingService.getBookingsByUserId(userId);
            return ResponseEntity.ok(bookings);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    
    @GetMapping("/passenger/name")
    public ResponseEntity<?> getBookingsByPassengerName(@RequestParam String firstName, 
                                                       @RequestParam String lastName) {
        try {
            List<BookingResponseDTO> bookings = bookingService.getBookingsByPassengerName(firstName, lastName);
            return ResponseEntity.ok(bookings);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/passenger/firstname")
    public ResponseEntity<?> getBookingsByPassengerFirstName(@RequestParam String firstName) {
        try {
            List<BookingResponseDTO> bookings = bookingService.getBookingsByPassengerFirstName(firstName);
            return ResponseEntity.ok(bookings);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/user/email")
    public ResponseEntity<?> getBookingsByUserEmail(@RequestParam String email) {
        try {
            List<BookingResponseDTO> bookings = bookingService.getBookingsByUserEmail(email);
            return ResponseEntity.ok(bookings);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}