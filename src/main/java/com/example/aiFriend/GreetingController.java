package com.example.aiFriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
public class GreetingController {
        @GetMapping("/hello")
        public String hello() {
            return "안녕 나는 혜인이 친구 ai이야";
        }
        
}
