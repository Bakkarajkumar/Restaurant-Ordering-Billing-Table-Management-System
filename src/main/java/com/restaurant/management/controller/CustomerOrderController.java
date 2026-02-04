package com.restaurant.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.restaurant.management.model.CustomerOrder;
import com.restaurant.management.service.CustomerOrderService;
import com.restaurant.management.service.FoodService;
import com.restaurant.management.service.RestaurantTableService;

@Controller
@RequestMapping("/orders")
public class CustomerOrderController {

    @Autowired
    private CustomerOrderService orderService;

    @Autowired
    private RestaurantTableService tableService;

    @Autowired
    private FoodService foodService;

    // SHOW ADD ORDER PAGE
    @GetMapping("/add")
    public String addOrderForm(Model model) {

        model.addAttribute("tables", tableService.getAllTables());
        model.addAttribute("foods", foodService.getAllFoods());

        return "add-order";
    }

    // SAVE ORDER (AUTO BILL CALCULATION)
    @PostMapping("/save")
    public String saveOrder(@RequestParam Long tableId,
                            @RequestParam Long foodId,
                            @RequestParam int quantity) {

        orderService.placeOrder(tableId, foodId, quantity);

        return "redirect:/orders/list";
    }

    // LIST ALL ORDERS
    @GetMapping("/list")
    public String listOrders(Model model) {

        List<CustomerOrder> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);

        return "order-list";
    }

    // CHECKOUT (FREE TABLE)
    @GetMapping("/checkout/{orderId}")
    public String checkout(@PathVariable Long orderId) {

        orderService.checkout(orderId);

        return "redirect:/orders/list";
    }
}
