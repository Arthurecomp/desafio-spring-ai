package com.arthur.budgeting;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GOOGLE_API_KEY", matches = ".+")
public class OpenAiChatModel {
    @Autowired
    GoogleGenAiChatModel googleGenAiChatModel;

    @Test
    void deve_executar_soma_no_prompt(){
        var chatClient = ChatClient.builder(googleGenAiChatModel)
                .defaultSystem("Voce é um matemárico")
                .build();
        var response = chatClient
                .prompt("Some 10 mais 20,. Depois subtraia 30 do resultado anterior. Exiba apenas o resultado sem explicações")
                .call().content();

        assertThat(response).contains("0");
        System.out.println(response);

    }
}
