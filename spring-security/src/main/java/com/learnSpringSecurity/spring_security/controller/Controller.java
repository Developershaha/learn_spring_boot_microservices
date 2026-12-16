package com.learnSpringSecurity.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String saHello() {
        return "hey i am hello world oky ";
    }

    @GetMapping("/hi")
    public String hi(){
        return  "hi";
        }
}
