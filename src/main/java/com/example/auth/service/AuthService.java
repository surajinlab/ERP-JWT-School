package com.example.auth.service;

import com.example.auth.dto.SignupRequest;
import com.example.auth.entity.AppUser;
import com.example.auth.entity.Role;
import com.example.auth.repository.AppUserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AppUserRepository repository,
            PasswordEncoder passwordEncoder) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public String signup(SignupRequest request) {

        if (repository.existsByUsername(request.username())) {
            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (repository.existsByEmail(request.email())) {
            throw new IllegalArgumentException(
                    "Email already exists");
        }

        AppUser user = new AppUser();

        user.setUsername(request.username());
        user.setEmail(request.email());

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(request.password())
        );

        // Public signup always creates STUDENT
        user.setRole(Role.STUDENT);

        repository.save(user);

        return "Registration successful";
    }
}