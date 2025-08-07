package com.example.demo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Simple health check controller
 */
@RestController
@RequestMapping("/api")
@Slf4j
@CrossOrigin(origins = "*")
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        log.info("Health check requested");

        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "Simple REST Service",
                "timestamp", LocalDateTime.now(),
                "message", "Service is running and ready for MCP integration!"
        ));
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> info() {
        return ResponseEntity.ok(Map.of(
                "application", "Simple REST Service",
                "version", "1.0.0",
                "description", "A minimal Spring Boot service for testing MCP PostgreSQL integration",
                "framework", "Spring Boot 3.2.1",
                "java", System.getProperty("java.version"),
                "profiles", "default"
        ));
    }
}