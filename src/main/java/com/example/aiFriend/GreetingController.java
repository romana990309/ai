package com.example.aiFriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class GreetingController {
        @GetMapping("/hello")
        public String hello(
            @RequestParam(name = "name", defaultValue = "레이") String name,
            @RequestParam(name = "age", required = false) Integer age,
            @RequestParam(name = "address", required = false) String address
        ) {
                if (age == null) {
                            return "안녕, " + name + "! 반가워.";
                                                                        }
                  if (address == null) {
                            return "안녕, " + name + "!"+ age + "살이구나";
                                                                        }                                                       
                            return "안녕, " + name + "! " + age + "살이구나." +address + "에 살고있구나!";
            }

        
}
