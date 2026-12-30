package com.example.AIService.controller;

import com.example.AIService.dto.ChatRequest;
import com.example.AIService.dto.ChatResponse;
import com.example.AIService.service.GeminiAIService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final GeminiAIService geminiAIService;

    public AIController(GeminiAIService geminiAIService) {
        this.geminiAIService = geminiAIService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {

        String answer =
                geminiAIService.getAIResponse(request.message());

        return ResponseEntity.ok(
                new ChatResponse(answer)
        );
    }
}