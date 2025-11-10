package com.recipe_bot.recipe_bot.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel){
        this.chatModel = chatModel;
    }

    public String chat(String userMessage){
        return chatModel.call(userMessage);
    }

}
