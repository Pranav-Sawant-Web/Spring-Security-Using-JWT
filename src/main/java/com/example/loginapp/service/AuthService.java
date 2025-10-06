package com.example.loginapp.service;

import com.example.loginapp.dto.AuthResponse;
import com.example.loginapp.dto.LoginRequest;
import com.example.loginapp.dto.RegisterRequest;
import com.example.loginapp.entity.User;
import com.example.loginapp.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest registerRequest) {
        // Check if username already exists
        if (userService.existsByUsername(registerRequest.getUsername())) {
            return new AuthResponse("Username is already taken!", null, false);
        }

        // Check if email already exists
        if (userService.existsByEmail(registerRequest.getEmail())) {
            return new AuthResponse("Email is already in use!", null, false);
        }

        // Create new user
        User user = userService.createUser(
                registerRequest.getUsername(),
                registerRequest.getEmail(),
                registerRequest.getPassword()
        );

        return new AuthResponse("User registered successfully!", user.getUsername(), true);
    }

    public AuthResponse login(LoginRequest loginRequest) {
        Optional<User> userOptional = userService.findByUsername(loginRequest.getUsername());

        if (userOptional.isEmpty()) {
            return new AuthResponse("Invalid username or password!", null, false);
        }

        User user = userOptional.get();

        if (!user.isEnabled()) {
            return new AuthResponse("Account is disabled!", null, false);
        }

        if (!userService.validatePassword(loginRequest.getPassword(), user.getPassword())) {
            return new AuthResponse("Invalid username or password!", null, false);
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getUsername());

        return new AuthResponse("Login successful!", user.getUsername(), true);
    }

    public String generateToken(String username) {
        return jwtUtil.generateToken(username);
    }
}
