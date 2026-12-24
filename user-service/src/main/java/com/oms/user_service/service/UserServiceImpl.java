package com.oms.user_service.service;


import com.oms.user_service.dto.UserRequest;
import com.oms.user_service.dto.UserResponse;
import com.oms.user_service.entity.User;
import com.oms.user_service.exception.DuplicateEmailException;
import com.oms.user_service.exception.UserNotFoundException;
import com.oms.user_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor

public class UserServiceImpl implements  UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(UserResponse request) {
        String email = normalizeEmail(request.email());
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("User already exists with email: " + email);
        }
        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());
        User saveUser = userRepository.save(user);

        return mapToResponse(saveUser);
    }


    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        User userid = userRepository.findById(id).orElse(null);

        return mapToResponse(userid);


    }

    public UserResponse updateUser(Long id, UserResponse request) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        String email = normalizeEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("User already exists with email: " + email);
        }
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());

        User updateUser = userRepository.save(user);
        return mapToResponse(updateUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
    }


    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );

    }





    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }



}
