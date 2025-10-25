package com.demo.security.spring_security_6.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("")
    public String Welcome() {
        return "Welcome to Spring Security Application";
    }
}
