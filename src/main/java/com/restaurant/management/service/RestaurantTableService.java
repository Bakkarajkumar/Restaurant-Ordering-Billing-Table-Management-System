package com.restaurant.management.service;

import java.util.List;
import com.restaurant.management.model.RestaurantTable;

public interface RestaurantTableService {
    void saveTable(RestaurantTable table);
    List<RestaurantTable> getAllTables();
    RestaurantTable getTableById(Long id);
}
