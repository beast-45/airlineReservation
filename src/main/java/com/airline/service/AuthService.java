package com.airline.service;

import com.airline.dto.AuthResponse;
import com.airline.dto.LoginRequest;
import com.airline.service.impl.AuthServiceImpl;

public interface AuthService {
    AuthResponse login(LoginRequest loginRequest);
    void logout(String token);
    boolean validateToken(String token);
    AuthServiceImpl.UserSession getUserFromToken(String token);
    void initAdminUser();
    String forgotPassword(String email);
    String resetPassword(String token, String newPassword);
}