package com.securityexample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class WelcomeController {
    @GetMapping("/welcome")
    public String hello(){
        return "welcome";
    }

    @GetMapping("/api/v1/hello")
    public string namashte() {
        return "Namshte";
    }

    @GetMapping("/hi")
    public String hi(){
        return "hi";
    }
}
