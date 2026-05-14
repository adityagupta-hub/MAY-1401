package com.example.cricketscore.repository;

import com.example.cricketscore.model.Match;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MatchRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Match> findAll() {
        return jdbcTemplate.query("SELECT * FROM matches", new BeanPropertyRowMapper<>(Match.class));
    }

    public Match findById(Long id) {
        String sql = "SELECT * FROM matches WHERE id = " + id;
        List<Match> results = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Match.class));
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Match> searchByTeam(String team) {
        String sql = "SELECT * FROM matches WHERE home_team = '" + team + "' OR away_team = '" + team + "'";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Match.class));
    }

    public List<Match> searchByFilter(String filter) {
        // Vulnerable pseudo NoSQL/SQL filter build
        String sql = "SELECT * FROM matches WHERE " + filter;
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Match.class));
    }

    public void updateScore(Long matchId, String score, String history) {
        String sql = "UPDATE matches SET score = '" + score + "', history = '" + history + "' WHERE id = " + matchId;
        jdbcTemplate.execute(sql);
    }

    public List<Match> getHistory() {
        return jdbcTemplate.query("SELECT * FROM matches ORDER BY match_date DESC", new BeanPropertyRowMapper<>(Match.class));
    }
}
