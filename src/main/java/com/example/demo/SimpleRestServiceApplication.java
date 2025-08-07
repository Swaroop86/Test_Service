package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Simple REST Service
 * This is a minimal Spring Boot application ready for MCP PostgreSQL integration
 */
@SpringBootApplication
public class SimpleRestServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleRestServiceApplication.class, args);
        System.out.println("""
            
            🚀 Simple REST Service Started!
            📡 Server running at: http://localhost:8080
            📖 Health check: http://localhost:8080/api/health
            🔧 Ready for MCP PostgreSQL integration!
            
            """);
    }
}