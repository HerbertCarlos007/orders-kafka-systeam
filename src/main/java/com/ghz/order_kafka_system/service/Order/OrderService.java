package com.ghz.order_kafka_system.service.Order;

import com.ghz.order_kafka_system.dtos.OrderRequestDTO;
import com.ghz.order_kafka_system.dtos.PaymentResultDTO;
import com.ghz.order_kafka_system.entity.Order;
import com.ghz.order_kafka_system.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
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
        return orderRepository.save(order);
    }

    @KafkaListener(topics = "payments.events", groupId = "orders-service-group", containerFactory = "paymentKafkaListenerContainerFactory")
    public void orderStatus(PaymentResultDTO payment) {
        System.out.println("Pagamento recebido : " + payment);

        Order order = orderRepository.findById(payment.orderId())
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        order.setStatus(payment.status());
        orderRepository.save(order);
    }

}
