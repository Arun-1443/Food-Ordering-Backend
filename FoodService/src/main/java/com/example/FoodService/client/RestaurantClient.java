package com.example.FoodService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "RESTAURANT-SERVICE",
        path = "/api/restaurants"
)
public interface RestaurantClient {

    @GetMapping("/{id}")
    RestaurantResponse getRestaurantById(
            @PathVariable("id") Long id
    );
}