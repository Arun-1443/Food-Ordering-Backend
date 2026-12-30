
package com.example.OrderService.controller;

import com.example.OrderService.entity.CustomerOrder;
import com.example.OrderService.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {
    @Autowired
    Environment env;
    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    // Place order
    @PostMapping
    public ResponseEntity<CustomerOrder> placeOrder(
            @RequestBody CustomerOrder order) {

        if (order.getItems() == null || order.getItems().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        double total = order.getItems().stream()
                .mapToDouble(item ->
                        item.getPrice() * item.getQuantity())
                .sum();

        order.setTotalAmount(total);
        order.setStatus("PLACED");

        return ResponseEntity.ok(repository.save(order));
    }

    // Get all orders
    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return repository.findAll();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerOrder> getOrderById(
            @PathVariable Long id) {
        System.out.println(env.getProperty("local.server.port"));
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get orders by user
    @GetMapping("/user/{userId}")
    public List<CustomerOrder> getOrdersByUser(
            @PathVariable Long userId) {

        return repository.findByUserId(userId);
    }

    // Update order status
    @PutMapping("/{id}/status")
    public ResponseEntity<CustomerOrder> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return repository.findById(id)
                .map(order -> {
                    order.setStatus(status.toUpperCase());
                    return ResponseEntity.ok(repository.save(order));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Cancel/delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
