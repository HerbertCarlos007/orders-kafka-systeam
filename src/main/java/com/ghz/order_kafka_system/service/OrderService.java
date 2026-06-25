package com.ghz.order_kafka_system.service;

import com.ghz.order_kafka_system.dtos.OrderRequestDTO;
import com.ghz.order_kafka_system.entity.Order;
import com.ghz.order_kafka_system.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(OrderRequestDTO orderDto) {
        Order order = new Order();
        order.setProductId(orderDto.productId());
        order.setCustomerId(orderDto.customerId());
        order.setQuantity(orderDto.quantity());
        order.setTotalAmount(orderDto.totalAmount());
        order.setStatus(orderDto.status());
        order.setPaymentMethod(orderDto.paymentMethod());
        System.out.println("CHEGOU NO CREATE ORDER" + order.toString());
        return orderRepository.save(order);
    }

}
