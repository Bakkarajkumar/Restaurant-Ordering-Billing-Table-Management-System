package com.restaurant.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.restaurant.management.model.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {
}
