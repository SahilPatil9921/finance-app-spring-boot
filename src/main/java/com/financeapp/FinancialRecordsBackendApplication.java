package com.financeapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.financeapp.entities.Role;
import com.financeapp.entities.User;
import com.financeapp.repositories.UserRepository;

@SpringBootApplication
public class FinancialRecordsBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinancialRecordsBackendApplication.class, args);
    }

   
    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

         
            boolean adminExists = userRepository.existsByRole(Role.ADMIN);

            if (!adminExists) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("✅ Default admin created");
            } else {
                System.out.println("ℹ️ Admin already exists, skipping creation");
            }
        };
    }
}