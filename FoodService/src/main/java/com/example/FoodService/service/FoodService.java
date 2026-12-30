package com.example.FoodService.service;

import com.example.FoodService.entity.Food;
import com.example.FoodService.repository.FoodRepository;
import com.example.FoodService.client.RestaurantClient;
import com.example.FoodService.client.RestaurantResponse;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;
    private final RestaurantClient restaurantClient;

    public FoodService(
            FoodRepository foodRepository,
            RestaurantClient restaurantClient) {

        this.foodRepository = foodRepository;
        this.restaurantClient = restaurantClient;
    }

    // Validate restaurant before saving food
    private void validateRestaurant(Long restaurantId) {

        if (restaurantId == null) {
            throw new RuntimeException("Restaurant ID is required");
        }

        RestaurantResponse restaurant =
                restaurantClient.getRestaurantById(restaurantId);

        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }

        if (!Boolean.TRUE.equals(restaurant.getActive())) {
            throw new RuntimeException("Restaurant is inactive");
        }
    }

    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    public Food getFoodById(Long id) {

        return foodRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Food not found with ID: " + id));
    }

    public Food addFood(Food food) {

        validateRestaurant(food.getRestaurantId());

        food.setId(null);

        return foodRepository.save(food);
    }

    public Food updateFood(Long id, Food updatedFood) {

        Food existingFood = getFoodById(id);

        validateRestaurant(updatedFood.getRestaurantId());

        existingFood.setName(updatedFood.getName());
        existingFood.setDescription(updatedFood.getDescription());
        existingFood.setCategory(updatedFood.getCategory());
        existingFood.setPrice(updatedFood.getPrice());
        existingFood.setImageUrl(updatedFood.getImageUrl());
        existingFood.setRestaurantId(updatedFood.getRestaurantId());
        existingFood.setAvailable(updatedFood.isAvailable());

        return foodRepository.save(existingFood);
    }

    public void deleteFood(Long id) {

        Food food = getFoodById(id);

        foodRepository.delete(food);
    }

    public List<Food> getFoodsByRestaurant(Long restaurantId) {

        return foodRepository.findByRestaurantId(restaurantId);
    }

    public List<Food> searchFoods(String name) {

        return foodRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Food> getAvailableFoods() {

        return foodRepository.findByAvailableTrue();
    }
}