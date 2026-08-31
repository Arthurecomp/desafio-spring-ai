package com.arthur.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GOOGLE_API_KEY", matches = ".+")
public class GoogleAiChatModelIT {
    @Autowired
    GoogleGenAiChatModel googleGenAiChatModel;

    @Test
    void receber_resposta(){
        var resposta = googleGenAiChatModel.call("Olá gemini");
        System.out.println(resposta);
    }
}
