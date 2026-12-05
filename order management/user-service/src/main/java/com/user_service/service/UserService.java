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

    @Transactional

    // create user
    public UserResponse createUser(UserRequest request) {

        String email = normaliseEmail(request.email());

        if (userRepository.existsByEmails(email)) {
            throw new DuplicateEmailException("User already exits with email " + email);
        }

        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());

        User saveUser = userRepository.save(user);
        return mapToResponse(saveUser);
    }

    ;

    // get all users
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // get user by id

    private UserResponse getUserById(Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with " + id));
        return mapToResponse(user);
    }

    // update user
    private UserResponse updateUser(Long id, UserRequest userRequest) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with " + id));
        String email = normaliseEmail(userRequest.email());
        if (userRepository.existsByEmailAndIdNOt(email, id)) {
            throw new DuplicateEmailException("Email already used by another user " + email);
        }
        user.setPhone(userRequest.name().trim());
        user.setEmail(email);
        user.setPhone(userRequest.phone());
        User updateUser = userRepository.save(user);
        return mapToResponse(updateUser);
    }


    // delete user

    private void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with " + id));
        userRepository.delete(user);
    }

    private String normaliseEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );

    }

}
