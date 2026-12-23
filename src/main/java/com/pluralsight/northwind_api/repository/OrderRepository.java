package com.pluralsight.northwind_api.repository;

import com.pluralsight.northwind_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByCustomerId(String customerId);
    List<Order> findByEmployeeId(int employeeId);
}