package com.learning.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.mystarter.WelcomeService;

@RestController
public class StarterTestController {

    @Autowired(required = false)
    private WelcomeService welcomeService;

    @GetMapping("/starter-message")
    public String getMsg() {
        return welcomeService != null ? welcomeService.getMessage() : "Starter disabled";
    }
}