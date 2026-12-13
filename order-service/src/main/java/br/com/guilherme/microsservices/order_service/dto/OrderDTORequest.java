package br.com.guilherme.microsservices.order_service.dto;

import br.com.guilherme.microsservices.order_service.model.OrderItem;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record OrderDTORequest(@NotNull UUID customerId,
                              @NotNull List<OrderItemRequest> items) {
}
