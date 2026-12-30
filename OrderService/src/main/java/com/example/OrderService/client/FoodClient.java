package com.example.OrderService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "FOOD-SERVICE", path = "/api/foods")
public interface FoodClient {

    @GetMapping("/{id}")
    Map<String, Object> getFoodById(@PathVariable("id") Long id);
}