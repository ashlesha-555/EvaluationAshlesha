package com.example.service;

import com.example.entity.UserAshlesha;
import com.example.repository.UserAshleshaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserAshleshaRepository UserAshley;

    public UserAshlesha addUser(UserAshlesha user) {
        UserAshley.save(user);
        return user;
    }

    public UserAshlesha getUserById(Long id) {
        Optional<UserAshlesha> user = UserAshley.findById(id);
        return user.orElse(null);
    }
}
