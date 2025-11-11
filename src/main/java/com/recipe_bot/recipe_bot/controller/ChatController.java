package com.recipe_bot.recipe_bot.controller;

import com.recipe_bot.recipe_bot.service.ChatService;
import com.recipe_bot.recipe_bot.service.PromptChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;
    private final PromptChatService promptChatService;

    public ChatController(ChatService chatService, PromptChatService promptChatService){
        this.chatService = chatService;
        this.promptChatService = promptChatService;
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

    /**
     * POST /expert-cook
     * Chat with an AI cook
     * { message : "How to make coffee" }
     */
    @PostMapping("/expert-cook")
    public Map<String, String> chatWithExpertCook(@RequestBody Map<String, String> request){
        String message = request.get("message");
        String response = promptChatService.chatWithCookingExpert(message);
        return Map.of(
                "user", message,
                "mode" , "expert-cook",
                "assistant", response
        );
    }

    @PostMapping("/comedian")
    public Map<String, String> chatWithComedian(@RequestBody Map<String, String> request){
        String message = request.get("message");
        String response = promptChatService.chatWithComedian(message);
        return Map.of(
                "user", message,
                "mode" , "comedian",
                "assistant", response
        );
    }

    @PostMapping("/persona-chat")
    public Map<String, String> chatWithPersona(@RequestBody Map<String, String> request){
        String message = request.get("message");
        String persona = request.get("persona");
        String response = promptChatService.chatWithSystemPrompt(persona, message);
        return Map.of(
                "user", message,
                "persona", persona,
                "mode" , "persona-chat",
                "assistant", response
        );
    }
}
