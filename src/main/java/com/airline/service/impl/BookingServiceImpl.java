package com.airline.service.impl;

import com.airline.dto.BookingRequestDTO;
import com.airline.dto.BookingResponseDTO;
import com.airline.dto.FlightDTO;
import com.airline.dto.PassengerDTO;
import com.airline.entity.*;
import com.airline.repository.BookingRepository;
import com.airline.repository.FlightRepository;
import com.airline.repository.PassengerRepository;
import com.airline.repository.UserRepository;
import com.airline.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

	private final BookingRepository bookingRepository;
	private final FlightRepository flightRepository;
	private final UserRepository userRepository;
	private final PassengerRepository passengerRepository;

	@Autowired
	public BookingServiceImpl(BookingRepository bookingRepository, 
			FlightRepository flightRepository,
			UserRepository userRepository,
			PassengerRepository passengerRepository) {
		this.bookingRepository = bookingRepository;
		this.flightRepository = flightRepository;
		this.userRepository = userRepository;
		this.passengerRepository = passengerRepository;
	}

	@Override
	@Transactional
	public BookingResponseDTO createBooking(BookingRequestDTO bookingRequest, Long userId) {
		// Get flight and user
		Flight flight = flightRepository.findById(bookingRequest.getFlightId())
				.orElseThrow(() -> new RuntimeException("Flight not found"));

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found"));

		// Check seat availability (simplified for now)
		if (!isSeatAvailable(flight, bookingRequest.getClassType(), bookingRequest.getPassengers().size())) {
			throw new RuntimeException("Not enough seats available");
		}

		// Calculate total amount
		BigDecimal totalAmount = calculateTotalAmount(flight, bookingRequest.getClassType(), 
				bookingRequest.getPassengers().size());

		// Create booking
		Booking booking = new Booking();
		booking.setBookingReference(generateBookingReference());
		booking.setUser(user);
		booking.setFlight(flight);
		booking.setClassType(Booking.ClassType.valueOf(bookingRequest.getClassType()));
		booking.setNumberOfPassengers(bookingRequest.getPassengers().size());
		booking.setTotalAmount(totalAmount);
		booking.setStatus(Booking.BookingStatus.CONFIRMED);

		Booking savedBooking = bookingRepository.save(booking);

		// Create passengers
		List<Passenger> passengers = bookingRequest.getPassengers().stream()
				.map(passengerDTO -> createPassenger(passengerDTO, savedBooking))
				.collect(Collectors.toList());

		passengerRepository.saveAll(passengers);

		return convertToBookingResponseDTO(savedBooking);
	}


	@Override
	public BookingResponseDTO cancelBooking(Long bookingId, Long userId) {
	    Booking booking = bookingRepository.findById(bookingId)
	            .orElseThrow(() -> new RuntimeException("Booking not found"));

	    // Check if user owns the booking
	    if (!booking.getUser().getId().equals(userId)) {
	        throw new RuntimeException("Unauthorized to cancel this booking");
	    }

	    // ✅ ADD THIS CHECK: Prevent cancelling already cancelled bookings
	    if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
	        throw new RuntimeException("Booking is already cancelled");
	    }

	    // ✅ ADD THIS CHECK: Prevent cancelling completed flights (optional)
	    if (booking.getFlight().getDepartureTime().isBefore(java.time.LocalDateTime.now())) {
	        throw new RuntimeException("Cannot cancel booking for a flight that has already departed");
	    }

	    booking.setStatus(Booking.BookingStatus.CANCELLED);
	    Booking cancelledBooking = bookingRepository.save(booking);

	    return convertToBookingResponseDTO(cancelledBooking);
	}

	@Override
	public BookingResponseDTO getBookingByReference(String bookingReference) {
		Booking booking = bookingRepository.findByBookingReference(bookingReference)
				.orElseThrow(() -> new RuntimeException("Booking not found"));

		return convertToBookingResponseDTO(booking);
	}

	// ✅ ADD THIS METHOD: Get bookings by user ID
	@Override
	public List<BookingResponseDTO> getBookingsByUserId(Long userId) {
	    // Debug: Check if user exists
	    System.out.println("🔍 Looking for user with ID: " + userId);
	    
	    // List all users in database for debugging
	    List<User> allUsers = userRepository.findAll();
	    System.out.println("📊 Users in database:");
	    allUsers.forEach(user -> System.out.println("   - ID: " + user.getId() + ", Email: " + user.getEmail()));
	    
	    // Get user first
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    
	    // Get bookings by user
	    List<Booking> bookings = bookingRepository.findByUser(user);
	    
	    System.out.println("✅ Found " + bookings.size() + " bookings for user: " + user.getEmail());
	    
	    return bookings.stream()
	            .map(this::convertToBookingResponseDTO)
	            .collect(Collectors.toList());
	}

	private boolean isSeatAvailable(Flight flight, String classType, int passengers) {
		// Simplified availability check - in real scenario, check against booked seats
		if ("ECONOMY".equals(classType)) {
			return flight.getEconomySeats() >= passengers;
		} else {
			return flight.getBusinessSeats() >= passengers;
		}
	}

	private BigDecimal calculateTotalAmount(Flight flight, String classType, int passengers) {
		BigDecimal pricePerPerson = "ECONOMY".equals(classType) ? 
				flight.getEconomyPrice() : flight.getBusinessPrice();
		return pricePerPerson.multiply(BigDecimal.valueOf(passengers));
	}

	private String generateBookingReference() {
		return "BK" + System.currentTimeMillis();
	}

	private Passenger createPassenger(PassengerDTO passengerDTO, Booking booking) {
		Passenger passenger = new Passenger();
		passenger.setFirstName(passengerDTO.getFirstName());
		passenger.setLastName(passengerDTO.getLastName());
		passenger.setDateOfBirth(passengerDTO.getDateOfBirth());
		passenger.setBooking(booking);
		return passenger;
	}

	private BookingResponseDTO convertToBookingResponseDTO(Booking booking) {
		BookingResponseDTO response = new BookingResponseDTO();
		response.setId(booking.getId());
		response.setBookingReference(booking.getBookingReference());
		response.setUserId(booking.getUser().getId());

		// Convert flight to DTO
		FlightDTO flightDTO = convertFlightToDTO(booking.getFlight());
		response.setFlight(flightDTO);

		response.setBookingDate(booking.getBookingDate());
		response.setTotalAmount(booking.getTotalAmount());
		response.setStatus(booking.getStatus().name());
		response.setClassType(booking.getClassType().name());
		response.setNumberOfPassengers(booking.getNumberOfPassengers());

		// FIX: Load passengers eagerly or fetch them separately
		List<Passenger> passengers = passengerRepository.findByBookingId(booking.getId());
		List<PassengerDTO> passengerDTOs = passengers.stream()
				.map(this::convertPassengerToDTO)
				.collect(Collectors.toList());
		response.setPassengers(passengerDTOs);

		return response;
	}

	private FlightDTO convertFlightToDTO(Flight flight) {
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

		// Add available seats (simplified for now)
		dto.setAvailableEconomySeats(flight.getEconomySeats());
		dto.setAvailableBusinessSeats(flight.getBusinessSeats());

		return dto;
	}

	private PassengerDTO convertPassengerToDTO(Passenger passenger) {
		PassengerDTO dto = new PassengerDTO();
		dto.setFirstName(passenger.getFirstName());
		dto.setLastName(passenger.getLastName());
		dto.setDateOfBirth(passenger.getDateOfBirth());
		dto.setSeatNumber(passenger.getSeatNumber());
		return dto;
	}
	
	
	@Override
	public List<BookingResponseDTO> getBookingsByPassengerName(String firstName, String lastName) {
	    List<Booking> bookings = bookingRepository.findByPassengerName(firstName, lastName);
	    System.out.println("🔍 Found " + bookings.size() + " bookings for passenger: " + firstName + " " + lastName);
	    return bookings.stream()
	            .map(this::convertToBookingResponseDTO)
	            .collect(Collectors.toList());
	}

	@Override
	public List<BookingResponseDTO> getBookingsByPassengerFirstName(String firstName) {
	    List<Booking> bookings = bookingRepository.findByPassengerFirstName(firstName);
	    System.out.println("🔍 Found " + bookings.size() + " bookings for passenger: " + firstName);
	    return bookings.stream()
	            .map(this::convertToBookingResponseDTO)
	            .collect(Collectors.toList());
	}
	
	@Override
	public List<BookingResponseDTO> getBookingsByUserEmail(String email) {
	    List<Booking> bookings = bookingRepository.findByUserEmail(email);
	    System.out.println("🔍 Found " + bookings.size() + " bookings for email: " + email);
	    return bookings.stream()
	            .map(this::convertToBookingResponseDTO)
	            .collect(Collectors.toList());
	}
}