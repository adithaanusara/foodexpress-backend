package com.foodexpress.backend.service;

import com.foodexpress.backend.dto.PaymentRequest;
import com.foodexpress.backend.entity.Order;
import com.foodexpress.backend.entity.Payment;
import com.foodexpress.backend.enums.PaymentStatus;
import com.foodexpress.backend.exception.ResourceNotFoundException;
import com.foodexpress.backend.repository.OrderRepository;
import com.foodexpress.backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment createPayment(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId()).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        Payment payment = Payment.builder()
                .order(order)
                .paymentMethod(request.getPaymentMethod())
                .amount(order.getTotalAmount())
                .status(PaymentStatus.COMPLETED)
                .paidAt(LocalDateTime.now())
                .build();
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() { return paymentRepository.findAll(); }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
    }
}
