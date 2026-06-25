package com.ghz.order_kafka_system.controller;

import com.ghz.order_kafka_system.dtos.OrderRequestDTO;
import com.ghz.order_kafka_system.entity.Order;
import com.ghz.order_kafka_system.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequestDTO orderDto) {
        return ResponseEntity.status(HttpStatus.OK).body(orderService.createOrder(orderDto));
    }
}
