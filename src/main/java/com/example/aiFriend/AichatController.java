package com.example.aiFriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController @RequestMapping 
public class AichatController {
   private final AiChatService aiChatServic;
        public AichatController(AiChatService aiChatServic){
            this.aiChatServic = aiChatServic;
    }

    @GetMapping("/chat")
        public String chat(
            @RequestParam (name = "question",defaultValue = "안녕 AI")String question
        ) {
            return aiChatServic.chat(question);
        }
   
        
}/* 
 // 4. 채팅프롬프트변수 선언
                // 5. 시스템 프롬프트 작성및 등록
                var prompt = chatClient.prompt();
                // 6. 유저 프롬프트(실제 하고 질문) 작성및 등록
                String question = "안녕";
                var aiRequest = prompt.user(question);
                // 7. AI서버로 전송 응답대기
                var result = aiRequest.call();
                // 8. ai응답내용 출력
                String callContent = result.content();
                // 9. 또는 요청한 웹브라우저(웹클라이언트)에게
                    // ai결과 응답보냄
                    return callContent;*/