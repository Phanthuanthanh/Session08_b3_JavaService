package com.example.b3.controller;

import com.example.b3.dto.PaymentRequest;
import com.example.b3.dto.RefundRequest;
import com.example.b3.entity.Transaction;
import com.example.b3.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
@Validated
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/domestic")
    public ResponseEntity<Transaction> processDomestic(@Valid @RequestBody PaymentRequest request) {
        Transaction t = service.processDomesticPayment(request);
        return ResponseEntity.ok(t);
    }

    @PostMapping("/international")
    public ResponseEntity<Transaction> processInternational(@Valid @RequestBody PaymentRequest request) {
        Transaction t = service.processInternationalPayment(request);
        return ResponseEntity.ok(t);
    }

    @PostMapping("/refund")
    public ResponseEntity<Transaction> processRefund(@Valid @RequestBody RefundRequest request) {
        Transaction t = service.processRefund(request);
        return ResponseEntity.ok(t);
    }
}

