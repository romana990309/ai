package com.example.aiFriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service 
public class AiChatService {
       // 1. 채팅클라이언트(챗봇웹화면같은) 선언
      private final ChatClient chatClient;
       // 2. 생성자에서 채팅클라이언트 초기화
       public AiChatService(ChatClient.Builder builder){
            this.chatClient = builder.build();
                                                         }
        public String chat(String question){
         return chatClient.prompt()
         .system("너는 영어로 대답해")
            .user(question)
            .call()
            .content();}
}
