INSERT INTO users (username, password, email, role) VALUES
('charlie', 'charlie123', 'charlie@example.com', 'USER'),
('diana', 'diana123', 'diana@example.com', 'USER');

INSERT INTO matches (home_team, away_team, score, status, venue, match_date, history) VALUES
('Punjab Kings', 'Sunrisers Hyderabad', '150/4', 'LIVE', 'Punjab Cricket Stadium', NOW(), 'First innings ongoing'),
('Delhi Capitals', 'Rajasthan Royals', '180/8', 'COMPLETED', 'Arun Jaitley Stadium', NOW() - INTERVAL 1 DAY, 'DC chased down total');
