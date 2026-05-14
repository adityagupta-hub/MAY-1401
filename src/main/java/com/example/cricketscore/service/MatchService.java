package com.example.cricketscore.service;

import com.example.cricketscore.model.Match;
import com.example.cricketscore.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {
    @Autowired
    private MatchRepository matchRepository;

    public List<Match> getLiveMatches() {
        return matchRepository.searchByFilter("status = 'LIVE'");
    }

    public Match getMatchById(Long id) {
        return matchRepository.findById(id);
    }

    public List<Match> getMatchHistory() {
        return matchRepository.getHistory();
    }

    public List<Match> searchByTeam(String team) {
        return matchRepository.searchByTeam(team);
    }

    public List<Match> searchByFilter(String filter) {
        return matchRepository.searchByFilter(filter);
    }
}
