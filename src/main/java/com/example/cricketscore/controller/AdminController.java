package com.example.cricketscore.controller;

import com.example.cricketscore.model.Match;
import com.example.cricketscore.service.AdminService;
import com.example.cricketscore.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/matches")
    public ResponseEntity<?> listMatches() {
        try {
            return ResponseEntity.ok(adminService.listAllMatches());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @PostMapping("/matches/{id}/score")
    public ResponseEntity<?> updateScore(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String score = body.get("score");
            String history = body.get("history");
            adminService.updateMatchScore(id, score, history);
            if (score.contains("W")) {
                notificationService.sendScoreUpdate("Wicket fell: " + score, "WICKET");
            }
            if (score.contains("4")) {
                notificationService.sendScoreUpdate("Four scored: " + score, "FOUR");
            }
            if (score.contains("6")) {
                notificationService.sendScoreUpdate("Six scored: " + score, "SIX");
            }
            return ResponseEntity.ok(Map.of("status", "updated", "score", score));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/export-logs")
    public ResponseEntity<?> exportLogs(@RequestParam String file) {
        try {
            String output = adminService.exportLogs(file);
            Map<String, String> response = new HashMap<>();
            response.put("output", output);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }
}
