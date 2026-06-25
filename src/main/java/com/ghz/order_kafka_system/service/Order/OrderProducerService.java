package com.ghz.order_kafka_system.service.Order;

import com.ghz.order_kafka_system.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProducerService {

    private final KafkaTemplate<String, Object> producerTemplate;

    public void sendOrder(Order order) {
        System.out.println("Sending order: " + order);
        producerTemplate.send("order.created",order);
    }
}
