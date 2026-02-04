package com.restaurant.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.restaurant.management.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
