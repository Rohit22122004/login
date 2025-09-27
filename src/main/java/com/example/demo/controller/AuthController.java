package com.example.demo.controller;




import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.PublicKeyResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse response = userService.register(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            AuthResponse response = userService.login(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/keys/{userId}")
    public ResponseEntity<List<PublicKeyResponse>> getPublicKeys(@PathVariable String userId) {
        try {
            List<PublicKeyResponse> keys = userService.getPublicKeys(userId);
            return ResponseEntity.ok(keys);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/keys/username/{username}")
    public ResponseEntity<PublicKeyResponse> getPublicKeyByUsername(@PathVariable String username) {
        try {
            PublicKeyResponse key = userService.getPublicKeyByUsername(username);
            return ResponseEntity.ok(key);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
