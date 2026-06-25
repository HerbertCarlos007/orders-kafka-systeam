package com.ghz.order_kafka_system.service.payment;

import com.ghz.order_kafka_system.dtos.OrderResponseDTO;
import com.ghz.order_kafka_system.dtos.PaymentResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentProducerService paymentProducerService;

    @KafkaListener(topics = "order.created", groupId = "orders-service-group")
    public void processPayment(OrderResponseDTO order) {
        boolean approved = Math.random() > 0.2;

        PaymentResultDTO result = new PaymentResultDTO(
                order.id(),
                approved ? "PAID" : "FAILED"
        );

        paymentProducerService.send(result);
    }
}
