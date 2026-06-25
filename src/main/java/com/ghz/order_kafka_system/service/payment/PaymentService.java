package com.ghz.order_kafka_system.service.payment;

import ch.qos.logback.core.joran.conditional.ThenAction;
import com.ghz.order_kafka_system.dtos.OrderResponseDTO;
import com.ghz.order_kafka_system.dtos.PaymentResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentProducerService paymentProducerService;

    @KafkaListener(topics = "order.created", groupId = "orders-service-group", containerFactory = "orderKafkaListenerContainerFactory")
    public void processPayment(OrderResponseDTO order) {

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        boolean approved = Math.random() > 0.3;
        PaymentResultDTO result = new PaymentResultDTO(
                order.id(),
                approved ? "PAID" : "FAILED"
        );

        paymentProducerService.send(result);
    }
}
