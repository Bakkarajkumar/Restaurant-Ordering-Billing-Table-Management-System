package com.restaurant.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.restaurant.management.model.RestaurantTable;

public interface RestaurantTableRepository
        extends JpaRepository<RestaurantTable, Long> {

    long countByStatus(String status);
}
