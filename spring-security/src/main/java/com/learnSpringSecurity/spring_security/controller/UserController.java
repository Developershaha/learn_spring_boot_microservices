package com.learnSpringSecurity.spring_security.controller;

import com.learnSpringSecurity.spring_security.JwtService;
import com.learnSpringSecurity.spring_security.UserRepository;
import com.learnSpringSecurity.spring_security.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final  AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/encodePassword")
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

    @PostMapping("/authenticate")
    public String authenticate(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );
        if (authentication.isAuthenticated()) {
         return  jwtService.generateToken(authRequest.getUsername());
        }
        return null;
    }

}
