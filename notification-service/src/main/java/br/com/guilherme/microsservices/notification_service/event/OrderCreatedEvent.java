package br.com.guilherme.microsservices.notification_service.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderCreatedEvent(UUID eventId,
                                Instant occurredAt,
                                UUID orderId,
                                UUID customerId,
                                BigDecimal totalAmount,
                                List<Item> items) {
    public record Item(
            UUID productId,
            Integer quantity,
            BigDecimal unitPrice
    ) {}
}

