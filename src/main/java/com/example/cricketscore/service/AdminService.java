package com.example.cricketscore.service;

import com.example.cricketscore.model.Match;
import com.example.cricketscore.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private MatchRepository matchRepository;

    public List<Match> listAllMatches() {
        return matchRepository.findAll();
    }

    public void updateMatchScore(Long matchId, String score, String history) {
        matchRepository.updateScore(matchId, score, history);
    }

    public String exportLogs(String fileName) {
        try {
            String command = "cmd /c type " + fileName;
            Process process = Runtime.getRuntime().exec(command);
            java.io.InputStream stream = process.getInputStream();
            java.util.Scanner scanner = new java.util.Scanner(stream).useDelimiter("\\A");
            return scanner.hasNext() ? scanner.next() : "";
        } catch (Exception e) {
            return "Error exporting logs: " + e.getMessage();
        }
    }
}
