package br.com.guilherme.microsservices.order_service.messaging;

import br.com.guilherme.microsservices.order_service.event.OrderCreatedEvent;
import br.com.guilherme.microsservices.order_service.model.OrderModel;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class OrderEventPublisher {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishOrderCreated(OrderModel order){
        OrderCreatedEvent event = new OrderCreatedEvent(
                UUID.randomUUID(),
                Instant.now(),
                order.getId(),
                order.getCustomerId(),
                order.getItems().stream() .map(item -> new OrderCreatedEvent.Item(
                                item.getProductId(),
                                item.getQuantity(),
                                item.getUnitPrice()))
                        .toList()
        );
        rabbitTemplate.convertAndSend("orders.exchange", "order.created");
    }
}
