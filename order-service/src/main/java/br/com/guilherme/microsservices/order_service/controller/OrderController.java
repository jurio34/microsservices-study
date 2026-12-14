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
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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
    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderDTOResponse> getOrder(@PathVariable UUID id){
        OrderDTOResponse response = orderService.getOrder(id);
        return ResponseEntity.ok(response);
    }
}
