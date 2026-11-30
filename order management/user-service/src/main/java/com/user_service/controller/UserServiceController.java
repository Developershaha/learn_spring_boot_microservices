package com.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserServiceController {

    @GetMapping("/health")
    public String heathCheck(){
        return "User service is up and running";
    }
}
