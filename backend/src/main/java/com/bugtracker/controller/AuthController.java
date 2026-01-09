package com.bugtracker.controller;

import com.bugtracker.dto.LoginRequest;
import com.bugtracker.dto.LoginResponse;
import com.bugtracker.dto.RegisterRequest;
import com.bugtracker.dto.UserDTO;
import com.bugtracker.model.User;
import com.bugtracker.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody RegisterRequest request) {
        try {
            User user = authService.register(request);
            UserDTO userDTO = new UserDTO(user.getId(), user.getUsername(), user.getEmail(), user.getName());
            return ResponseEntity.ok(userDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
