package com.developer.security01.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/welcome")
public class WelcomeController {

    @GetMapping
    public Map<String, String> welcome(){
        return Collections.singletonMap("msg", "Welcome to Spring Security");
    }
}
