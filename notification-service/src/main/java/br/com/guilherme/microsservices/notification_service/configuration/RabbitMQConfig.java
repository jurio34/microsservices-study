package br.com.guilherme.microsservices.notification_service.configuration;

import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange("orders.exchange");
    }
    @Bean
    public Queue orderCreatedQueue(){
        return QueueBuilder.durable("notification.order-created").build();
    }
    @Bean
    public Binding orderCreatedBinding(TopicExchange exchange, Queue orderCreatedQueue){
        return BindingBuilder.bind(orderCreatedQueue).to(exchange).with("order.created");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
