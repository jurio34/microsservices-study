package br.com.guilherme.microsservices.order_service.dto;

import br.com.guilherme.microsservices.order_service.model.OrderModel;
import br.com.guilherme.microsservices.order_service.model.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderDTOResponse(UUID id,
                               UUID customerId,
                               OrderStatus status,
                               BigDecimal totalAmount,
                               Instant createdAt,
                               List<OrderItemResponse> items) {
    public static OrderDTOResponse from(OrderModel order) {
        return new OrderDTOResponse(
                order.getId(),
                order.getCustomerId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getItems().stream()
                        .map(OrderItemResponse::from)
                        .toList()
        );
    }
}

