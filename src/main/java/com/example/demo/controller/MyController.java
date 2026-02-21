package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.cert.Extension;
import java.util.Map;

@RestController
public class MyController {

    @GetMapping("/hello")
    @PreAuthorize("hasRole('USER')")
    public String sayHello(Authentication authentication) {
        return "Hello"+ authentication.getName();
    }
    @GetMapping("/bye")
    @PreAuthorize("hasRole('ADMIN')")
    public String sayBye(Authentication authentication) {
        return "bye" + authentication.getName();
    }
}
