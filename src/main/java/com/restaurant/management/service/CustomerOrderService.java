package com.restaurant.management.service;

import java.util.List;
import com.restaurant.management.model.CustomerOrder;

public interface CustomerOrderService {

    void placeOrder(Long tableId, Long foodId, int quantity);

    List<CustomerOrder> getAllOrders();

    void checkout(Long orderId);

}
