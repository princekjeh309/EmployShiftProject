package com.example.shiftboard.controller;

import com.example.shiftboard.dto.LoginRequest;
import com.example.shiftboard.model.UserEntity;
import com.example.shiftboard.repository.UserRepository;
import com.example.shiftboard.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService,
                          UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        String token = authService.authenticate(req);

        UserEntity user = userRepository.findByEmail(req.getEmail()).orElseThrow();

        Map<String, Object> res = new HashMap<>();
        res.put("token", token);
        res.put("role", user.getRole().name());
        res.put("email", user.getEmail());
        res.put("employeeId", user.getEmployeeId());

        return ResponseEntity.ok(res);
    }
}
