package com.recipe_bot.recipe_bot.controller;

import com.recipe_bot.recipe_bot.service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    /**
     * POST {message : "Hey, can you provide the recipe for my grandmother's butter paneer"}
     * {"userMessage" : "LLM_response"}
     */
    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request){
        String userMessage = request.get("message");
        String response = chatService.chat(userMessage);
        return Map.of(
                "user" , userMessage,
                "recipe_bot", response
        );
    }
}
