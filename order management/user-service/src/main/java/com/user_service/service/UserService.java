
package com.user_service.service;

import com.user_service.dto.UserRequest;
import com.user_service.dto.UserResponse;
import com.user_service.entity.User;
import com.user_service.exception.DuplicateEmailException;
import com.user_service.exception.UserNotFoundException;
import com.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    // Create user
    @Transactional
    public UserResponse createUser(UserRequest request) {

        String email = normaliseEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException(
                    "User already exists with email " + email
            );
        }

        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    // Get all users
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get user by ID
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id " + id
                        )
                );

        return mapToResponse(user);
    }

    // Update user
    @Transactional
    public UserResponse updateUser(Long id, UserRequest userRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id " + id
                        )
                );

        String email = normaliseEmail(userRequest.email());

        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateEmailException(
                    "Email already used by another user " + email
            );
        }

        user.setName(userRequest.name().trim());
        user.setEmail(email);
        user.setPhone(userRequest.phone());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    // Delete user
    @Transactional
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with id " + id
                        )
                );

        userRepository.delete(user);
    }

    // Normalize email
    private String normaliseEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    // Convert Entity to DTO
    private UserResponse mapToResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
