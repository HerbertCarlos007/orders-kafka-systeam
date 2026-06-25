package com.ghz.order_kafka_system.service.payment;

import com.ghz.order_kafka_system.dtos.PaymentResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentProducerService {

    private final KafkaTemplate<String, Object> producerTemplate;

    public void send(PaymentResultDTO payment) {
        producerTemplate.send("payments.events", payment);
    }
}
