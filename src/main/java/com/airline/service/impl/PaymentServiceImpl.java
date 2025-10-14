package com.airline.service.impl;

import com.airline.dto.PaymentDTO;
import com.airline.dto.PaymentRequestDTO;
import com.airline.entity.Booking;
import com.airline.entity.Payment;
import com.airline.repository.BookingRepository;
import com.airline.repository.PaymentRepository;
import com.airline.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Autowired
    public PaymentServiceImpl(PaymentRepository paymentRepository, 
                            BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public PaymentDTO processPayment(PaymentRequestDTO paymentRequest) {
        // Get booking
        Booking booking = bookingRepository.findById(paymentRequest.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Validate payment amount
        if (paymentRequest.getAmount().compareTo(booking.getTotalAmount()) != 0) {
            throw new RuntimeException("Payment amount does not match booking amount");
        }

        // Simulate payment processing (in real app, integrate with payment gateway)
        boolean paymentSuccess = simulatePaymentProcessing(paymentRequest);

        // Create payment record
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(paymentRequest.getAmount());
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(generateTransactionId());
        payment.setStatus(paymentSuccess ? Payment.PaymentStatus.SUCCESS : Payment.PaymentStatus.FAILED);

        Payment savedPayment = paymentRepository.save(payment);

        // Update booking status if payment successful
        if (paymentSuccess) {
            booking.setStatus(Booking.BookingStatus.CONFIRMED);
            bookingRepository.save(booking);
        }

        return convertToPaymentDTO(savedPayment);
    }

    @Override
    public PaymentDTO getPaymentByBookingId(Long bookingId) {
        Payment payment = paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found for this booking"));
        
        return convertToPaymentDTO(payment);
    }

    private boolean simulatePaymentProcessing(PaymentRequestDTO paymentRequest) {
        // Simulate payment processing - in real app, integrate with payment gateway
        // For demo purposes, always return true
        // You can add validation logic here
        return true;
    }

    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }

    private PaymentDTO convertToPaymentDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment.getId());
        dto.setBookingId(payment.getBooking().getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setStatus(payment.getStatus().name());
        dto.setTransactionId(payment.getTransactionId());
        return dto;
    }
}