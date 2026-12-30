package com.example.AIService.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiAIService {

    private final Client geminiClient;
    private final FoodMenuService foodMenuService;

    @Value("${gemini.model}")
    private String model;

    public GeminiAIService(
            Client geminiClient,
            FoodMenuService foodMenuService) {

        this.geminiClient = geminiClient;
        this.foodMenuService = foodMenuService;
    }

    public String getAIResponse(String userMessage) {

        // Fetch actual food items from Food Service
        String foodMenu = foodMenuService.getFoodMenu();

        String prompt = """
                You are an AI food assistant for a food ordering application.

                Your responsibilities:
                1. Recommend food based on customer preferences.
                2. Suggest vegetarian and non-vegetarian meals.
                3. Help customers choose food based on budget.
                4. Answer questions about the available food menu.
                5. Be friendly and concise.

                IMPORTANT RULES:
                - Use only the food information provided below.
                - Do not invent food names, prices, or availability.
                - If a requested food is not in the menu, say so.
                - Do not claim an order has been placed.
                - If the menu is unavailable, explain that clearly.
                - Do not provide medical or allergy safety guarantees.

                AVAILABLE FOOD MENU:
                %s

                CUSTOMER QUESTION:
                %s

                Give a helpful answer to the customer.
                """.formatted(foodMenu, userMessage);

        try {

            GenerateContentResponse response =
                    geminiClient.models.generateContent(
                            model,
                            prompt,
                            null
                    );

            String answer = response.text();

            if (answer == null || answer.isBlank()) {
                return "Sorry, I could not generate a response. Please try again.";
            }

            return answer;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Gemini AI request failed: " + e.getMessage()
            );
        }
    }
}