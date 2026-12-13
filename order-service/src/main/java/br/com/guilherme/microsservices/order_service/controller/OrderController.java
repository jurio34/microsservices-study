package br.com.guilherme.microsservices.order_service.controller;

import br.com.guilherme.microsservices.order_service.dto.OrderCreatedResponse;
import br.com.guilherme.microsservices.order_service.dto.OrderDTORequest;
import br.com.guilherme.microsservices.order_service.dto.OrderDTOResponse;
import br.com.guilherme.microsservices.order_service.repository.OrderRepository;
import br.com.guilherme.microsservices.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;

    @PostMapping("/orders")
    public ResponseEntity<OrderCreatedResponse> createOrder(@Valid @RequestBody OrderDTORequest orderRequest){
        OrderCreatedResponse response = orderService.createOrder(orderRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
