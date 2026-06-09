package com.example.hellodevops;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello DevOps World!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is UP";
    }
}