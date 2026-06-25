package com.ghz.order_kafka_system.dtos;

import java.math.BigDecimal;

public record OrderResponseDTO(
        Long id,
        Long productId,
        Long customerId,
        Integer quantity,
        BigDecimal totalAmount,
        String status,
        String paymentMethod) {
}