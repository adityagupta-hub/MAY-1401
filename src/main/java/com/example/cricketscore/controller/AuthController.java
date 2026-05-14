package com.example.cricketscore.controller;

import com.example.cricketscore.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body, HttpSession session) {
        try {
            String username = body.get("username");
            String password = body.get("password");
            String token = authService.login(username, password, session);
            if (token == null) {
                return ResponseEntity.badRequest().body("Invalid credentials");
            }
            Map<String, String> result = new HashMap<>();
            result.put("token", token);
            result.put("sessionId", session.getId());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Map<String, String> body) {
        try {
            String username = body.get("username");
            String password = body.get("password");
            String email = body.get("email");
            String token = authService.signup(username, password, email);
            if (token == null) {
                return ResponseEntity.badRequest().body("User already exists");
            }
            Map<String, String> result = new HashMap<>();
            result.put("hashedPassword", token);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }
}
