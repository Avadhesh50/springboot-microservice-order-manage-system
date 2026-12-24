package com.oms.user_service.service;

import com.oms.user_service.dto.UserResponse;

public interface UserService {
    UserResponse createUser(UserResponse request);
//        UserResponseDTO getUserById(Long id);
//        List<UserResponseDTO> getAllUsers();
       UserResponse updateUser(Long id, UserResponse request);
//        void deleteUser(Long id);
    }

