package com.portfolio.api.config;

import com.portfolio.api.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {
    
    private final AuthService authService;
    
    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            if (!authService.adminExists()) {
                try {
                    authService.createAdminUser("admin", "admin@portfolio.com", "admin123");
                    log.info("Default admin user created:");
                    log.info("Username: admin");
                    log.info("Password: admin123");
                    log.info("Email: admin@portfolio.com");
                    log.info("Please change the default password after first login!");
                } catch (Exception e) {
                    log.error("Failed to create default admin user: {}", e.getMessage());
                }
            } else {
                log.info("Admin user already exists, skipping initialization");
            }
        };
    }
}
