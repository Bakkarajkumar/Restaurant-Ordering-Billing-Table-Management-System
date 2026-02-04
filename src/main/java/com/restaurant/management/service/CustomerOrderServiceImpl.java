package com.restaurant.management.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.management.model.CustomerOrder;
import com.restaurant.management.model.Food;
import com.restaurant.management.model.OrderItem;
import com.restaurant.management.model.RestaurantTable;
import com.restaurant.management.repository.CustomerOrderRepository;
import com.restaurant.management.repository.FoodRepository;
import com.restaurant.management.repository.OrderItemRepository;
import com.restaurant.management.repository.RestaurantTableRepository;

@Service
public class CustomerOrderServiceImpl implements CustomerOrderService {

    @Autowired
    private CustomerOrderRepository orderRepo;

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Autowired
    private FoodRepository foodRepo;

    @Autowired
    private OrderItemRepository itemRepo;

    /**
     * PLACE ORDER WITH AUTO BILL CALCULATION
     */
    @Override
    public void placeOrder(Long tableId, Long foodId, int quantity) {

        // 1. Fetch existing table & food
        RestaurantTable table = tableRepo.findById(tableId).orElse(null);
        Food food = foodRepo.findById(foodId).orElse(null);

        if (table == null || food == null) {
            return; // safety check
        }

        // 2. Create new order
        CustomerOrder order = new CustomerOrder();
        order.setTable(table);
        order.setOrderTime(LocalDateTime.now());

        // 3. Calculate total
        double totalAmount = food.getPrice() * quantity;
        order.setTotalAmount(totalAmount);

        // 4. Save order first
        orderRepo.save(order);

        // 5. Create order item
        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setFood(food);
        item.setQuantity(quantity);
        item.setPrice(food.getPrice());

        itemRepo.save(item);

        // 6. Mark table as OCCUPIED
        table.setStatus("OCCUPIED");
        tableRepo.save(table);
    }

    /**
     * FETCH ALL ORDERS
     */
    @Override
    public List<CustomerOrder> getAllOrders() {
        return orderRepo.findAll();
    }

    /**
     * CHECKOUT / FREE TABLE
     */
    @Override
    public void checkout(Long orderId) {

        CustomerOrder order = orderRepo.findById(orderId).orElse(null);

        if (order != null) {
            RestaurantTable table = order.getTable();
            table.setStatus("AVAILABLE");
            tableRepo.save(table);
        }
    }
}
