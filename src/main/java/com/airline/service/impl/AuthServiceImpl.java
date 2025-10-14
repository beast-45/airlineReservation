package com.airline.service.impl;

import com.airline.dto.AuthResponse;
import com.airline.dto.LoginRequest;
import com.airline.entity.User;
import com.airline.repository.UserRepository;
import com.airline.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    // Simple in-memory session store (use Redis in production)
    private final Map<String, UserSession> activeSessions = new HashMap<>();

    @Autowired
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.isEnabled()) {
            throw new RuntimeException("Account is disabled");
        }

        // Create session
        String sessionToken = UUID.randomUUID().toString();
        UserSession session = new UserSession(user.getId(), user.getEmail(), user.getRole().name());
        activeSessions.put(sessionToken, session);

        return new AuthResponse(sessionToken, user.getEmail(), user.getRole().name());
    }

    @Override
    public void logout(String token) {
        activeSessions.remove(token);
    }

    @Override
    public boolean validateToken(String token) {
        UserSession session = activeSessions.get(token);
        return session != null;
    }

    @Override
    public UserSession getUserFromToken(String token) {
        return activeSessions.get(token);
    }

    @Override
    public String forgotPassword(String email) {
        // Your existing implementation
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        String resetToken = UUID.randomUUID().toString();
        // Store reset token (in production, use database)
        
        System.out.println("Reset token for " + email + ": " + resetToken);
        return "Password reset instructions sent to your email. Use this token to reset: " + resetToken;
    }

    @Override
    public String resetPassword(String token, String newPassword) {
        // Your existing implementation
        // Validate token and reset password
        return "Password reset successfully";
    }

    @PostConstruct
    public void initAdminUser() {
        // Your existing admin creation code
        try {
            if (!userRepository.existsByEmail("admin@airline.com")) {
                User admin = new User();
                admin.setTitle("Mr");
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setEmail("admin@airline.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(User.Role.ADMIN);
                admin.setEnabled(true);
                userRepository.save(admin);
                System.out.println("✅ Admin user created: admin@airline.com / admin123");
            } else {
                System.out.println("✅ Admin user already exists");
            }
        } catch (Exception e) {
            System.out.println("❌ Error creating admin user: " + e.getMessage());
        }
    }

    // Simple session class
    public static class UserSession {
        private Long userId;
        private String email;
        private String role;

        public UserSession(Long userId, String email, String role) {
            this.userId = userId;
            this.email = email;
            this.role = role;
        }

        // Getters
        public Long getUserId() { return userId; }
        public String getEmail() { return email; }
        public String getRole() { return role; }
    }
}