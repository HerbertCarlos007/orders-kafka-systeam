package com.ghz.order_kafka_system.dtos;

import java.math.BigDecimal;

public record OrderRequestDTO(
        Long productId,
        Long customerId,
        Integer quantity,
        BigDecimal totalAmount,
        String status,
        String paymentMethod) {
}
