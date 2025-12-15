package com.example.shiftboard.service;

import com.example.shiftboard.dto.LoginRequest;
import com.example.shiftboard.model.UserEntity;
import com.example.shiftboard.repository.UserRepository;
import com.example.shiftboard.security.JwtUtils;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public AuthService(UserRepository userRepository, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }

    public String authenticate(LoginRequest req) {

        UserEntity user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        // SIMPLE PASSWORD CHECK
        if (!req.getPassword().equals(user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtils.generateToken(user);
    }
}
