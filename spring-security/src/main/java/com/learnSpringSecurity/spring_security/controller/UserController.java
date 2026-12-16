package com.learnSpringSecurity.spring_security.controller;

import com.learnSpringSecurity.spring_security.UserRepository;
import com.learnSpringSecurity.spring_security.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/encodePassword")
    public String saveUserWithEncodedPassword(
            @RequestParam String username,
            @RequestParam String password) {

        UserEntity user = new UserEntity();

        user.setUsername(username);

        // Encode password before saving
        user.setPassword(passwordEncoder.encode(password));

        user.setActive(true);

        userRepository.save(user);

        return "User saved successfully!";
    }
}
