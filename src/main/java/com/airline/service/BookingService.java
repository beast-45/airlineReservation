package com.airline.service;

import java.util.List;

import com.airline.dto.BookingRequestDTO;
import com.airline.dto.BookingResponseDTO;

public interface BookingService {
    BookingResponseDTO createBooking(BookingRequestDTO bookingRequest, Long userId);
    BookingResponseDTO cancelBooking(Long bookingId, Long userId);
    BookingResponseDTO getBookingByReference(String bookingReference);
    //
    List<BookingResponseDTO> getBookingsByUserId(Long userId);
    
    List<BookingResponseDTO> getBookingsByPassengerName(String firstName, String lastName);
    List<BookingResponseDTO> getBookingsByPassengerFirstName(String firstName);
    List<BookingResponseDTO> getBookingsByUserEmail(String email);
}