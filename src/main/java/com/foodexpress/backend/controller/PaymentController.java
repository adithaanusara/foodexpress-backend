package com.foodexpress.backend.controller;

import com.foodexpress.backend.dto.PaymentRequest;
import com.foodexpress.backend.entity.Payment;
import com.foodexpress.backend.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping public Payment create(@RequestBody PaymentRequest request) { return paymentService.createPayment(request); }
    @GetMapping public List<Payment> getAll() { return paymentService.getAllPayments(); }
    @GetMapping("/{id}") public Payment getById(@PathVariable Long id) { return paymentService.getPaymentById(id); }
}
