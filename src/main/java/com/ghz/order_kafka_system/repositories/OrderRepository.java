package com.ghz.order_kafka_system.repositories;

import com.ghz.order_kafka_system.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
