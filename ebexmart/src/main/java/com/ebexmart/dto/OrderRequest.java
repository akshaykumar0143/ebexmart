package com.ebexmart.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest {
    @NotBlank
    private String orderNumber;

    @NotNull
    private BigDecimal amount;

    @NotBlank
    private String customerCode;
}
