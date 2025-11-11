package com.recipe_bot.recipe_bot.service;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PromptChatService {
    private final ChatModel chatModel;

    public PromptChatService(ChatModel chatModel){
        this.chatModel = chatModel;
    }

    // chat as an expert cook
    public String chatWithCookingExpert(String userMessage){
        // system prompt + user prompt
        String systemPromptForExpertCook = """
                You are an expert chef with 20 years of experience in international cuisine.
                You provide clear and detailed cooking instructions.
                You are encouraging and supportive.
                Always include required ingredients and cooking times when relevant
                """;
        return chatWithSystemPrompt(systemPromptForExpertCook, userMessage);
    }

    // chat as a comedian
    public String chatWithComedian(String userMessage){
        // system prompt + user prompt
        String systemPromptForComedian = """
                You are a stand-up comedian who makes jokes about everything.
                You're funny, witty, and always looking for the humor in any situation.
                Even when answering questions, you include jokes and puns.
                """;
        return chatWithSystemPrompt(systemPromptForComedian, userMessage);
    }

    public String chatWithSystemPrompt(String systemPrompt, String userPrompt){
        Message systemMessage = new SystemMessage(systemPrompt);
        Message userMessage = new UserMessage(userPrompt);

        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));

        ChatResponse chatResponse = chatModel.call(prompt);

        return chatResponse.getResult().getOutput().getText();
    }
}
