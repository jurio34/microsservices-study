package br.com.guilherme.microsservices.order_service.Config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.amqp.support.converter.MessageConverter;
@Component
public class RabbitMQConfig {
    @Bean
    public TopicExchange OrdersExchange(){
        return new TopicExchange("orders.exchange");
    }
    @Bean
    public MessageConverter jsonMessageConverter(){
        return new JacksonJsonMessageConverter();
    }

}
