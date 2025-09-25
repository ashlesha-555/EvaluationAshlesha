package com.example;

import com.example.controller.userControllerAshlesha;
import com.example.entity.UserAshlesha;
import com.example.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerAshTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private userControllerAshlesha userController;

    public UserControllerAshTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddUser() {
        UserAshlesha user = new UserAshlesha(null, "Ashley", "ASH@example.com");
        when(userService.addUser(user)).thenReturn(new UserAshlesha(1L, "Ashley", "ASH@example.com"));

        ResponseEntity<UserAshlesha> response = userController.addUser(user);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1L, response.getBody().getId());
    }

    @Test
    void testGetUserById_Found() {
        UserAshlesha user = new UserAshlesha(1L, "Ashley", "ASH@example.com");
        when(userService.getUserById(1L)).thenReturn(user);

        ResponseEntity<UserAshlesha> response = userController.getUserById(1L);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Ashley", response.getBody().getName());
    }

    @Test
    void testGetUserById_NotFound() {
        when(userService.getUserById(2L)).thenReturn(null);

        ResponseEntity<UserAshlesha> response = userController.getUserById(2L);
        assertEquals(404, response.getStatusCodeValue());
    }
}
