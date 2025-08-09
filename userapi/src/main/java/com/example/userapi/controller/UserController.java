package com.example.userapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.userapi.model.User;
import com.example.userapi.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/register")
    public User registerUser(@RequestBody User u) {
        return userRepo.save(u);
    }

    @GetMapping("/all")
    public List<User> getAllUsers(@RequestParam String role) {
        if ("admin".equalsIgnoreCase(role)) {
            return userRepo.findAll();
        } else {
            throw new RuntimeException("Access denied: Only admin can view all users");
        }
    }
}
