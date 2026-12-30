
package com.example.FoodService.controller;

import com.example.FoodService.entity.Food;
import com.example.FoodService.service.FoodService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    // Get all foods
    @GetMapping
    public ResponseEntity<List<Food>> getAllFoods() {
        return ResponseEntity.ok(foodService.getAllFoods());
    }

    // Get food by ID
    @GetMapping("/{id}")
    public ResponseEntity<Food> getFoodById(@PathVariable Long id) {
        return ResponseEntity.ok(foodService.getFoodById(id));
    }

    // Add food
    @PostMapping
    public ResponseEntity<Food> addFood(@Valid @RequestBody Food food) {
        Food savedFood = foodService.addFood(food);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFood);
    }

    // Update food
    @PutMapping("/{id}")
    public ResponseEntity<Food> updateFood(
            @PathVariable Long id,
            @Valid @RequestBody Food food) {

        return ResponseEntity.ok(foodService.updateFood(id, food));
    }

    // Delete food
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
        return ResponseEntity.noContent().build();
    }

    // Foods by restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Food>> getFoodsByRestaurant(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                foodService.getFoodsByRestaurant(restaurantId));
    }

    // Search foods
    @GetMapping("/search")
    public ResponseEntity<List<Food>> searchFoods(
            @RequestParam String name) {

        return ResponseEntity.ok(foodService.searchFoods(name));
    }

    // Available foods
    @GetMapping("/available")
    public ResponseEntity<List<Food>> getAvailableFoods() {
        return ResponseEntity.ok(foodService.getAvailableFoods());
    }
}
