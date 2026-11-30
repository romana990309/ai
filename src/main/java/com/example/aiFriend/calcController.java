package com.example.aiFriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
public class calcController {
    @GetMapping("/calc")
    public String calc() {
        int a = 8/2*(2+2);
        String x = String.valueOf(a);
        return "8/2*(2+2)=" +x;
    }
    
}
