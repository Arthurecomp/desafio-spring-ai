package com.arthur.budgeting.controller;

import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatModelController {

    private final GoogleGenAiChatModel googleGenAiChatModel;

    public ChatModelController(GoogleGenAiChatModel googleGenAiChatModel) {
        this.googleGenAiChatModel = googleGenAiChatModel;
    }

    @GetMapping("/chat-model")
    public String chatModel(@RequestParam String prompt) {
        return googleGenAiChatModel.call(prompt);
    }
}