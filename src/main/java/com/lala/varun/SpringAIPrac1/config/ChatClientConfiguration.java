package com.lala.varun.SpringAIPrac1.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfiguration {

    @Bean
    public ChatClient getChatClient(ChatClient.Builder builder){
        ChatOptions chatOptions = ChatOptions.builder()
                .model("gemma3:1b")
                .build();
        return builder.defaultOptions(chatOptions).build();
    }
}
