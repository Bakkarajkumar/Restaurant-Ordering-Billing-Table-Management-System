package com.restaurant.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.restaurant.management.repository.CustomerOrderRepository;
import com.restaurant.management.repository.RestaurantTableRepository;

@Controller
public class DashboardController {

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Autowired
    private CustomerOrderRepository orderRepo;

    @GetMapping("/")
    public String dashboard(Model model) {

        long totalTables = tableRepo.count();
        long availableTables = tableRepo.countByStatus("AVAILABLE");
        long occupiedTables = tableRepo.countByStatus("OCCUPIED");
        long totalOrders = orderRepo.count();
        double totalRevenue = orderRepo.getTotalRevenue();

        model.addAttribute("totalTables", totalTables);
        model.addAttribute("availableTables", availableTables);
        model.addAttribute("occupiedTables", occupiedTables);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalRevenue", totalRevenue);

        return "dashboard";
    }
}
