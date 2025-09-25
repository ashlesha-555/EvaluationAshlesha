package com.example;

import com.example.entity.UserAshlesha;
import com.example.repository.UserAshleshaRepository;
import com.example.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserAshleshaRepository userAshleshaRepository;

    @InjectMocks
    private UserService userService;

    private UserAshlesha user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new UserAshlesha(1L, "Ashlesha", "ashlesha@example.com");
    }

    @Test
    void testAddUser() {
        when(userAshleshaRepository.save(user)).thenReturn(user);

        UserAshlesha savedUser = userService.addUser(user);

        assertNotNull(savedUser);
        assertEquals("Ashlesha", savedUser.getName());
        verify(userAshleshaRepository, times(1)).save(user);
    }

    @Test
    void testGetUserById_Found() {
        when(userAshleshaRepository.findById(1L)).thenReturn(Optional.of(user));

        UserAshlesha foundUser = userService.getUserById(1L);

        assertNotNull(foundUser);
        assertEquals("ashlesha@example.com", foundUser.getEmail());
        verify(userAshleshaRepository, times(1)).findById(1L);
    }

    @Test
    void testGetUserById_NotFound() {
        when(userAshleshaRepository.findById(2L)).thenReturn(Optional.empty());

        UserAshlesha result = userService.getUserById(2L);

        assertNull(result);
        verify(userAshleshaRepository, times(1)).findById(2L);
    }
}
