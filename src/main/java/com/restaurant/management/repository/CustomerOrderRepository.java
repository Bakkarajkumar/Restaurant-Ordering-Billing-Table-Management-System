package com.restaurant.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.restaurant.management.model.CustomerOrder;

public interface CustomerOrderRepository
        extends JpaRepository<CustomerOrder, Long> {

    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM CustomerOrder o")
    double getTotalRevenue();
}
