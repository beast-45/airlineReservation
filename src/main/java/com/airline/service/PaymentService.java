package com.airline.service;

import com.airline.dto.PaymentDTO;
import com.airline.dto.PaymentRequestDTO;

public interface PaymentService {
    PaymentDTO processPayment(PaymentRequestDTO paymentRequest);
    PaymentDTO getPaymentByBookingId(Long bookingId);
}