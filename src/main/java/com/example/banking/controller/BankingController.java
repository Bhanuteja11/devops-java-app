
package com.example.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class BankingController {

    @GetMapping("/health")
    public Map<String, String> health() {

        return Map.of(
                "application", "banking-customer-engagement",
                "status", "UP"
        );
    }

    @GetMapping("/message")
    public Map<String, String> message() {

        return Map.of(
                "message", "Welcome to Banking Customer Engagement API",
                "version", "1.0.0"
        );
    }
}
