package com.developer.security01.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loans")
public class LoansController {

    @GetMapping
    public Map<String, String> loans(){
        return Collections.singletonMap("msg", "This is the loans endpoint");
    }
}
