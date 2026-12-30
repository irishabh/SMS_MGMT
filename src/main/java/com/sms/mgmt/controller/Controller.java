package com.sms.mgmt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class Controller {

    @GetMapping("/hello")
    public Map <String, String> hello() {

        return Map.of(
            "application", "SMS Enterprise",
            "status", "RUNNING",
            "message", "Spring Boot Backend Initialized Successfully"
        );
    }
}