package com.example.InterviewAgent.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.stereotype.Service;

@Service
public class LLMService {
    ChatModel chatModel;

    public LLMService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String getResponse(String prompt) {
        ChatResponse response = chatModel.call(
                new Prompt(prompt,
                        OpenAiChatOptions.builder()
                                .model("gpt-5.1")
                                //.maxTokens(500)
                                .maxCompletionTokens(500)
                                .temperature(0.7)
                                .build())
        );
        return response.getResult().getOutput().getText();
    }
}
