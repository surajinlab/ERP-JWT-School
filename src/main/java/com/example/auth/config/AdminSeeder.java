package com.example.auth.config;

import com.example.auth.entity.AppUser;
import com.example.auth.entity.Role;
import com.example.auth.repository.AppUserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {

    @Bean
    CommandLineRunner createAdmin(AppUserRepository repository, PasswordEncoder encoder) {

        return args -> {

            if (!repository.existsByUsername("admin")) {

                AppUser admin = new AppUser();

                admin.setUsername("admin");
                admin.setEmail("admin@example.com");

                admin.setPassword(encoder.encode("Admin@123"));

                admin.setRole(Role.ADMIN);
                repository.save(admin);
            }
        };
    }
}