package com.example.b3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundRequest {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9_-]+$", message = "transactionCode contains invalid characters")
    private String transactionCode;

    @NotNull
    private Double amount;
}

