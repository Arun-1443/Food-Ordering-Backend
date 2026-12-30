package com.example.AIService.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class FoodMenuService {

    private final RestClient restClient;

    @Value("${food.service.url}")
    private String foodServiceUrl;

    public FoodMenuService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    public String getFoodMenu() {

        try {
            String menu = restClient.get()
                    .uri(foodServiceUrl)
                    .retrieve()
                    .body(String.class);

            return menu == null ? "No food data available." : menu;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to connect to Food Service: " + e.getMessage()
            );
        }
    }
}