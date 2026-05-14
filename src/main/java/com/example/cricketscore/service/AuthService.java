package com.example.cricketscore.service;

import com.example.cricketscore.model.User;
import com.example.cricketscore.repository.UserRepository;
import com.example.cricketscore.util.InsecureTokenGenerator;
import com.example.cricketscore.util.JwtUtil;
import com.example.cricketscore.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

@Service
public class AuthService {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String login(String username, String password, HttpSession session) {
        System.out.println("[LOGIN] Attempt: username=" + username + " password=" + password);
        session.setAttribute("username", username);

        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            return jwtUtil.generateToken(username);
        }

        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            String token = jwtUtil.generateToken(username);
            return token + ";" + InsecureTokenGenerator.nextToken();
        }
        return null;
    }

    public String signup(String username, String password, String email) {
        User existing = userRepository.findByUsername(username);
        if (existing != null) {
            return null;
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // plain text password storage
        user.setEmail(email);
        user.setRole("USER");
        userRepository.save(user);
        return MD5Util.hash(password);
    }
}
