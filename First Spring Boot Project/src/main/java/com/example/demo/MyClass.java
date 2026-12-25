package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class MyClass {
    

    @GetMapping("/hello")
    public String SayHello() {
        return "Hello Spring Boot!";
    }
    
}

