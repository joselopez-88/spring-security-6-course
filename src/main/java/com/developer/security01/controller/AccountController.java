package com.developer.security01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @GetMapping
    public Map<String, String> accounts(){
      return Collections.singletonMap("msg",  "This is the Accounts endpoint");
    }
}
