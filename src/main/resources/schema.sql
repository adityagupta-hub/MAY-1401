CREATE DATABASE IF NOT EXISTS cricket_score_db;
USE cricket_score_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    role VARCHAR(50) DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS matches (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    home_team VARCHAR(100),
    away_team VARCHAR(100),
    score VARCHAR(255),
    status VARCHAR(50),
    venue VARCHAR(255),
    match_date DATETIME,
    history TEXT
);

CREATE TABLE IF NOT EXISTS players (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    team VARCHAR(100),
    runs INT DEFAULT 0,
    wickets INT DEFAULT 0,
    matches INT DEFAULT 0
);

INSERT INTO users (username, password, email, role) VALUES
('admin', 'admin123', 'admin@example.com', 'ADMIN'),
('alice', 'password1', 'alice@example.com', 'USER'),
('bob', 'password2', 'bob@example.com', 'USER');

INSERT INTO matches (home_team, away_team, score, status, venue, match_date, history) VALUES
('Mumbai Indians', 'Chennai Super Kings', '120/2', 'LIVE', 'Wankhede Stadium', NOW(), 'Match started'),
('Royal Challengers Bangalore', 'Kolkata Knight Riders', '230/7', 'COMPLETED', 'M Chinnaswamy Stadium', NOW() - INTERVAL 2 DAY, 'RCB won by 15 runs');

INSERT INTO players (name, team, runs, wickets, matches) VALUES
('Rohit Sharma', 'Mumbai Indians', 45, 0, 18),
('MS Dhoni', 'Chennai Super Kings', 30, 0, 20),
('Virat Kohli', 'Royal Challengers Bangalore', 70, 0, 25),
('Andre Russell', 'Kolkata Knight Riders', 10, 2, 24);
