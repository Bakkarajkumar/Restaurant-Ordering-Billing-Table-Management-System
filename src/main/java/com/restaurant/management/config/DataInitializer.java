package com.restaurant.management.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.restaurant.management.model.RestaurantTable;
import com.restaurant.management.repository.RestaurantTableRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initTables(RestaurantTableRepository tableRepo) {
        return args -> {

            long count = tableRepo.count();

            if (count == 0) {
                for (int i = 1; i <= 6; i++) {
                    RestaurantTable table = new RestaurantTable();
                    table.setTableNumber(i);
                    table.setStatus("AVAILABLE");
                    tableRepo.save(table);
                }
                System.out.println("✅ 6 Tables created automatically");
            } else {
                System.out.println("ℹ Tables already exist, skipping creation");
            }
        };
    }
}
