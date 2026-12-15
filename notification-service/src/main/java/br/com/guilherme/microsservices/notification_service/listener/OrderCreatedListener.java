package br.com.guilherme.microsservices.notification_service.listener;

import br.com.guilherme.microsservices.notification_service.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {
    private static final Logger logger = LoggerFactory.getLogger(OrderCreatedListener.class);

    @RabbitListener(queues = "notification.order-created")
    public void listen(OrderCreatedEvent event){
        logger.info("Notificando cliente {}: pedido {} criado, total {}",
                event.customerId(), event.orderId(), event.totalAmount());
    }
}
