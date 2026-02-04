package com.restaurant.management.service;

import java.util.List;
import com.restaurant.management.model.Food;

public interface FoodService {
    void saveFood(Food food);
    List<Food> getAllFoods();
}
