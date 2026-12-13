package br.com.guilherme.microsservices.order_service.dto;

import br.com.guilherme.microsservices.order_service.model.OrderModel;
import br.com.guilherme.microsservices.order_service.model.OrderStatus;

import java.util.UUID;

public record OrderCreatedResponse(UUID Id, OrderStatus status) {
    public static OrderCreatedResponse from(OrderModel order) {
        return new OrderCreatedResponse(order.getId(), order.getStatus());
    }
}
