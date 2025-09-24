package com.example.controller;

import com.example.entity.UserAshlesha;
import com.example.service.userService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class userControllerAshlesha {
    private final userService useService;

    public userControllerAshlesha(userService userService) {
        this.useService = userService;
    }

    // Add User
    @PostMapping
    public ResponseEntity<UserAshlesha> addUser(@RequestBody UserAshlesha user) {
        return ResponseEntity.ok(useService.addUser(user));
    }

    // Get User by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserAshlesha> getUserById(@PathVariable Long id) {
        UserAshlesha user = useService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
}
