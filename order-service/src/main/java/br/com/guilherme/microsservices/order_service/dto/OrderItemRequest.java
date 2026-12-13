package br.com.guilherme.microsservices.order_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemRequest(@NotNull UUID productId,
                               @NotNull @Positive Integer quantity,
                               @NotNull @PositiveOrZero BigDecimal unitPrice) {
}
