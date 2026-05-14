package com.example.cricketscore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/docs")
public class ApiDocsController {
    @GetMapping("/public")
    public ResponseEntity<?> publicDocs() {
        return ResponseEntity.ok(Map.of(
                "description", "Live Cricket Score API documentation is exposed publicly.",
                "endpoints", Map.of(
                        "/auth/login", "POST",
                        "/auth/signup", "POST",
                        "/admin/matches/{id}/score", "POST",
                        "/api/matches/live", "GET"
                )
        ));
    }
}
