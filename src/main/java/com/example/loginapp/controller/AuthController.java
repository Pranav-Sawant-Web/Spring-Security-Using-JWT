package com.example.loginapp.controller;

import com.example.loginapp.dto.AuthResponse;
import com.example.loginapp.dto.LoginRequest;
import com.example.loginapp.dto.RegisterRequest;
import com.example.loginapp.service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseCookie;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"}, allowCredentials = "true")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        AuthResponse response = authService.register(registerRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest, 
                                            HttpServletResponse httpResponse) {
        AuthResponse response = authService.login(loginRequest);
        
        if (response.isSuccess()) {
            // Generate JWT token
            String token = authService.generateToken(loginRequest.getUsername());

            // Use ResponseCookie to set SameSite=None for cross-site dev on localhost
            ResponseCookie jwtCookie = ResponseCookie.from("jwt", token)
                    .httpOnly(true)
                    .secure(true) // Chrome requires Secure when SameSite=None; localhost is treated as secure
                    .path("/")
                    .maxAge(24 * 60 * 60)
                    .sameSite("None")
                    .build();

            httpResponse.addHeader("Set-Cookie", jwtCookie.toString());

            // Don't include token in response body for security
            response.setMessage("Login successful! Token stored in HTTP-only cookie.");
        }
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> logout(HttpServletResponse httpResponse) {
        // Create empty cookie to clear the JWT
        Cookie cookie = new Cookie("jwt", "");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expire immediately
        
        httpResponse.addCookie(cookie);
        
        AuthResponse response = new AuthResponse("Logged out successfully!", null, true);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/validate")
    public ResponseEntity<AuthResponse> validateToken(@CookieValue(value = "jwt", defaultValue = "") String token) {
        if (token.isEmpty()) {
            return ResponseEntity.ok(new AuthResponse("No token found", null, false));
        }
        
        // Token validation will be handled by JWT filter
        return ResponseEntity.ok(new AuthResponse("Token is valid", null, true));
    }
}
