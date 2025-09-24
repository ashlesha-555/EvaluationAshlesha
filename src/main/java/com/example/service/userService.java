package com.example.service;

import com.example.entity.UserAshlesha;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class userService {
    private final Map<Long, UserAshlesha> userStore = new HashMap<>();

    public UserAshlesha addUser(UserAshlesha user) {
        userStore.put(user.getId(), user);
        return user;
    }

    public UserAshlesha getUserById(Long id) {
        return userStore.get(id);
    }
}
