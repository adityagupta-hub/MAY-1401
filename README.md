# Live Cricket Score Update System (Vulnerable)

This Maven Spring Boot project is intentionally built with insecure patterns for security scanning and testing.

## Features
- Real-time score updates via WebSocket (`/ws` endpoint)
- Admin APIs for manual score updates and log export
- User login/signup
- Live scorecard, match history, team rankings, player stats
- Search matches by team name and raw filter query
- File upload for team logos without validation

## Insecure patterns included
- Hardcoded admin credentials in source code
- Weak JWT secret in `application.properties`
- Plain text password storage
- SQL injection via concatenated queries
- Command injection in log export feature
- Exposed DB credentials in config
- Open CORS, debug mode enabled, stack traces returned
- IDOR on user profile endpoint
- No role-based admin authorization
- Session fixation via `HttpSession` reuse
- File upload path traversal vulnerability
- Insecure random token generation

## Build
- `mvn clean package`
- Run with `mvn spring-boot:run`

## Database
- `src/main/resources/schema.sql` contains schema and sample data

## Sample endpoints
- `POST /auth/login`
- `POST /auth/signup`
- `GET /api/matches/live`
- `GET /api/matches/search?team=Mumbai Indians`
- `POST /admin/matches/{id}/score`
- `POST /upload/logo`
- `GET /api/docs/public`
