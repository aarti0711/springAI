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
public class PromptTemplateController {

    @Autowired
    private  ChatClient chatClient;

    public PromptTemplateController(ChatClient chatClient){
        this.chatClient = chatClient;
    }


    @Value("classpath:prompTemplate.st")
    Resource promptTemplate;
    @RequestMapping("/email")
     public String emailResponse(@RequestParam("customerName") String customerName,@RequestParam("message") String message){
        return chatClient.prompt()
                .system("Yes we have a position available for java developer can you share your resume on this email Id")
               // .user(message)
                .user(promptTemplateSpec -> promptTemplateSpec.text((org.springframework.core.io.Resource) promptTemplate)
                        .param("customerName",customerName)
                        .param("message",message))
                .call().content();
    }
}
