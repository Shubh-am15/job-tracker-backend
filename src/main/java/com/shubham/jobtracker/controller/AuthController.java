package com.shubham.jobtracker.controller;

import com.shubham.jobtracker.dto.LoginRequest;
import com.shubham.jobtracker.dto.SignupRequest;
import com.shubham.jobtracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public Map<String, Object> signup(@RequestBody SignupRequest request) {
        return userService.signup(request);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}