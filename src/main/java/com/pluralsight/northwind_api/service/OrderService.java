
package com.pluralsight.northwind_api.service;

import com.pluralsight.northwind_api.model.Order;
import com.pluralsight.northwind_api.model.OrderDetail;
import com.pluralsight.northwind_api.repository.OrderDetailRepository;
import com.pluralsight.northwind_api.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(int id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<OrderDetail> getOrderDetails(int orderId)
    {
        return orderDetailRepository.findByOrderId(orderId);
    }

    public Order addOrder(Order order) {
        // ID 0 means "new", so the database picks the real one
        order.setOrderId(0);
        return orderRepository.save(order);
    }

    public Order updateOrder(int id, Order order) {
        // use the ID from the URL, not the one in the body
        order.setOrderId(id);
        return orderRepository.save(order);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByEmployee(int employeeId) {
        return orderRepository.findByEmployeeId(employeeId);
    }

    public boolean orderExists(int id) {
        return orderRepository.existsById(id);
    }
}