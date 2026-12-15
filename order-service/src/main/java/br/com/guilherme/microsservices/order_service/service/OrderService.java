package br.com.guilherme.microsservices.order_service.service;

import br.com.guilherme.microsservices.order_service.dto.OrderCreatedResponse;
import br.com.guilherme.microsservices.order_service.dto.OrderDTORequest;
import br.com.guilherme.microsservices.order_service.dto.OrderDTOResponse;
import br.com.guilherme.microsservices.order_service.dto.OrderItemResponse;
import br.com.guilherme.microsservices.order_service.messaging.OrderEventPublisher;
import br.com.guilherme.microsservices.order_service.model.OrderItem;
import br.com.guilherme.microsservices.order_service.model.OrderModel;
import br.com.guilherme.microsservices.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderEventPublisher orderEventPublisher;
    @Transactional
    public OrderCreatedResponse createOrder(OrderDTORequest orderRequest) {
        List<OrderItem> items = orderRequest.items().stream()
                .map(item -> new OrderItem(item.productId(), item.quantity(), item.unitPrice()))
                .toList();
        OrderModel order = OrderModel.create(orderRequest.customerId(), items);
        OrderModel savedOrder = orderRepository.save(order);
        orderEventPublisher.publishOrderCreated(savedOrder);
    return OrderCreatedResponse.from(savedOrder);
    }
    @Transactional(readOnly = true)
     public OrderDTOResponse getOrder(UUID id){
        OrderModel order = orderRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "pedido não encontrado"));
        return OrderDTOResponse.from(order);

    }

}
