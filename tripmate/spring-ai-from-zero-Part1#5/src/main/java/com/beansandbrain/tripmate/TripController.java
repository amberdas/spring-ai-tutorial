package com.beansandbrain.tripmate;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
@RestController
public class TripController {
    private final ChatClient chatClient;
    public TripController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are TripMate, a friendly travel assistant for trips across India. Keep answers short.")
                .build();
    }
    @GetMapping("/ask")
    public String ask(@RequestParam String q) {
        return chatClient.prompt()
                .user(q)
                .call() 
                .content();
    }

    @GetMapping("/ask-detailed")
    public AnswerWithUsage askDetailed(@RequestParam String q) {
        ChatResponse response = chatClient.prompt()
                .user(q)
                .call()
                .chatResponse();
        String answer = response.getResult().getOutput().getText();
        Usage usage = response.getMetadata().getUsage();
        return new AnswerWithUsage(answer, usage.getPromptTokens(), usage.getCompletionTokens());
    }

    @GetMapping("/tagline")
    public String tagline(@RequestParam(defaultValue = "0.7") double temperature){

        return chatClient.prompt()
                .user("Write a one-line tourism tagline for Hampi, Karnataka.")
                .options(OllamaChatOptions.builder()
                        .temperature(temperature)
                        )
                .call()
                .content();

    }
}
