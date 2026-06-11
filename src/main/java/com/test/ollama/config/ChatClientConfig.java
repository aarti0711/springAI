package com.test.ollama.config;

import com.test.ollama.controller.ChatController;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    //private final ChatClientConfig chatClientConfig;

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder){
       return chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor()  )
                .defaultSystem("Hey any position available for a java developer?")
                .defaultUser("How can i help you?")
                .build();
    }
}
