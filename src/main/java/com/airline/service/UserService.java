package com.airline.service;

import com.airline.dto.UserRegistrationDTO;
import com.airline.dto.UserResponseDTO;
import com.airline.entity.User;

public interface UserService {
    User registerUser(UserRegistrationDTO registrationDTO);
    UserResponseDTO getUserProfile(Long userId);
}