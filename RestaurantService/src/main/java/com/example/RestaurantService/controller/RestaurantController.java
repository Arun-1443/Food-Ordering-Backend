package com.example.RestaurantService.controller;

import com.example.RestaurantService.entity.Restaurant;
import com.example.RestaurantService.repository.RestaurantRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantRepository restaurantRepository;

    // Get all restaurants
    @GetMapping
    public List<Restaurant> getAllRestaurants() {

        return restaurantRepository.findAll();
    }

    // Get restaurant by ID
    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable Long id) {

        return restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found"));
    }

    // Add restaurant
    @PostMapping
    public Restaurant addRestaurant(
            @RequestBody Restaurant restaurant) {

        return restaurantRepository.save(restaurant);
    }

    // Update restaurant
    @PutMapping("/{id}")
    public Restaurant updateRestaurant(
            @PathVariable Long id,
            @RequestBody Restaurant restaurant) {

        Restaurant existing = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found"));

        existing.setName(restaurant.getName());
        existing.setDescription(restaurant.getDescription());
        existing.setAddress(restaurant.getAddress());
        existing.setCuisine(restaurant.getCuisine());
        existing.setImageUrl(restaurant.getImageUrl());
        existing.setRating(restaurant.getRating());
        existing.setActive(restaurant.getActive());

        return restaurantRepository.save(existing);
    }

    // Delete restaurant
    @DeleteMapping("/{id}")
    public String deleteRestaurant(@PathVariable Long id) {

        restaurantRepository.deleteById(id);

        return "Restaurant deleted successfully";
    }
}