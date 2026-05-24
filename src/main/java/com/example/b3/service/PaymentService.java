package com.example.b3.service;

import com.example.b3.annotation.RequireManagerApproval;
import com.example.b3.annotation.RequireOtp;
import com.example.b3.dto.PaymentRequest;
import com.example.b3.dto.RefundRequest;
import com.example.b3.entity.Transaction;
import com.example.b3.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final TransactionRepository repository;

    public PaymentService(TransactionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Transaction processDomesticPayment(PaymentRequest request) {
        Transaction t = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("DOMESTIC")
                .build();
        return repository.save(t);
    }

    @RequireOtp
    @Transactional
    public Transaction processInternationalPayment(PaymentRequest request) {
        Transaction t = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("INTERNATIONAL")
                .build();
        return repository.save(t);
    }

    @RequireManagerApproval
    @Transactional
    public Transaction processRefund(RefundRequest request) {
        Optional<Transaction> original = repository.findByTransactionCode(request.getTransactionCode());
        Transaction refund = Transaction.builder()
                .transactionCode(generateTransactionCode())
                .amount(request.getAmount())
                .currency(original.map(Transaction::getCurrency).orElse("UNKNOWN"))
                .type("REFUND")
                .build();
        return repository.save(refund);
    }

    private String generateTransactionCode() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

