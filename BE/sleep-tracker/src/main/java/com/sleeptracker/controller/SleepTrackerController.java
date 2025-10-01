package com.sleeptracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sleep-tracker")
public class SleepTrackerController {

    @GetMapping
    public String greet() {
        return "Hello from Spring Boot!";
    }
}
