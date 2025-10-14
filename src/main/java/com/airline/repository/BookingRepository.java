package com.airline.repository;

import com.airline.entity.Booking;
import com.airline.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByUserIdOrderByBookingDateDesc(Long userId); // ADD THIS METHOD
    Optional<Booking> findByBookingReference(String bookingReference);
    
    
    
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.flight.id = :flightId AND b.classType = :classType AND b.status = 'CONFIRMED'")
    Integer countConfirmedBookingsByFlightAndClass(@Param("flightId") Long flightId, 
                                                   @Param("classType") Booking.ClassType classType);
    
    
    
    @Query("SELECT DISTINCT b FROM Booking b JOIN b.passengers p WHERE p.firstName = :firstName AND p.lastName = :lastName")
    List<Booking> findByPassengerName(@Param("firstName") String firstName, @Param("lastName") String lastName);

    // Find bookings by passenger first name (more flexible)
    @Query("SELECT DISTINCT b FROM Booking b JOIN b.passengers p WHERE p.firstName LIKE %:firstName%")
    List<Booking> findByPassengerFirstName(@Param("firstName") String firstName);
    
 // Find bookings by user email
    @Query("SELECT b FROM Booking b JOIN b.user u WHERE u.email = :email")
    List<Booking> findByUserEmail(@Param("email") String email);
}