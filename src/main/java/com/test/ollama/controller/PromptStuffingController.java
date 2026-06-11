package com.test.ollama.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptStuffingController {
    @Autowired
    private ChatClient chatClient;

    public PromptStuffingController(ChatClient chatClient){
        this.chatClient = chatClient;

    }
    @Value("classpath:systemPromptTemplate.st")
    Resource systemPromptTemplate;
    @RequestMapping("/promptstuffing")
    public String promptStuffing(@RequestParam("message") String message ){
        return chatClient.prompt()
               // .system((org.springframework.core.io.Resource) systemPromptTemplate)
                .user(message)
                .call().content();



    }
}
