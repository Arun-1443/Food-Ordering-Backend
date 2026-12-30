
 package com.example.OrderService.service;

import com.example.OrderService.client.FoodClient;
import com.example.OrderService.entity.CustomerOrder;
import com.example.OrderService.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private FoodClient foodClient;

    // Get all orders
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get orders by user ID
    public List<CustomerOrder> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // Get order by ID
    public Optional<CustomerOrder> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // Create order
    public CustomerOrder createOrder(CustomerOrder order) {
        return orderRepository.save(order);
    }

    // Update order
    public CustomerOrder updateOrder(Long id, CustomerOrder updatedOrder) {

        CustomerOrder existingOrder = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        return orderRepository.save(existingOrder);
    }

    // Delete order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // Get food details using OpenFeign
    public Map<String, Object> getFoodDetails(Long foodId) {
        return foodClient.getFoodById(foodId);
    }
}