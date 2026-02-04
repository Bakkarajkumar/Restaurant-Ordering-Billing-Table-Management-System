package com.restaurant.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.management.model.RestaurantTable;
import com.restaurant.management.repository.RestaurantTableRepository;

@Service
public class RestaurantTableServiceImpl implements RestaurantTableService {

    @Autowired
    private RestaurantTableRepository repository;

    @Override
    public void saveTable(RestaurantTable table) {
        repository.save(table);
    }

    @Override
    public List<RestaurantTable> getAllTables() {
        return repository.findAll();
    }

    @Override
    public RestaurantTable getTableById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
