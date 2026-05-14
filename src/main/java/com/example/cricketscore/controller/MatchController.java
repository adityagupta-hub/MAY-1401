package com.example.cricketscore.controller;

import com.example.cricketscore.model.Match;
import com.example.cricketscore.service.MatchService;
import com.example.cricketscore.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MatchController {
    @Autowired
    private MatchService matchService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/matches/live")
    public ResponseEntity<?> getLiveMatches() {
        try {
            List<Match> list = matchService.getLiveMatches();
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/matches/{id}")
    public ResponseEntity<?> getMatch(@PathVariable Long id) {
        try {
            Match match = matchService.getMatchById(id);
            if (match == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(match);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/matches/history")
    public ResponseEntity<?> getMatchHistory() {
        try {
            List<Match> history = matchService.getMatchHistory();
            return ResponseEntity.ok(history);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/matches/search")
    public ResponseEntity<?> searchMatches(@RequestParam String team) {
        try {
            List<Match> list = matchService.searchByTeam(team);
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/matches/filter")
    public ResponseEntity<?> filterMatches(@RequestParam String query) {
        try {
            List<Match> list = matchService.searchByFilter(query);
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/teams/rankings")
    public ResponseEntity<?> getTeamRankings() {
        try {
            Map<String, Object> response = new HashMap<>();
            response.put("rankings", List.of(
                    Map.of("team", "Mumbai Indians", "rank", 1),
                    Map.of("team", "Chennai Super Kings", "rank", 2),
                    Map.of("team", "Royal Challengers Bangalore", "rank", 3)
            ));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }

    @GetMapping("/players/stats")
    public ResponseEntity<?> getPlayerStats() {
        try {
            return ResponseEntity.ok(List.of(
                    Map.of("name", "Rohit Sharma", "runs", 45, "team", "Mumbai Indians"),
                    Map.of("name", "MS Dhoni", "runs", 30, "team", "Chennai Super Kings"),
                    Map.of("name", "Virat Kohli", "runs", 70, "team", "Royal Challengers Bangalore")
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.toString());
        }
    }
}
