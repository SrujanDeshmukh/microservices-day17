package com.example.testingdemo.services;

import com.example.testingdemo.entity.User;
import com.example.testingdemo.exception.UserNotFoundException;
import com.example.testingdemo.repository.UserRepository;
import com.example.testingdemo.service.UserService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void testSaveUser() {
        User user = new User(null, "Ashish", "ashish@gmail.com");
        User savedUser = new User(1L, "Ashish", "ashish@gmail.com");

        when(userRepository.save(user)).thenReturn(savedUser);

        User result = userService.saveUser(user);

        assertNotNull(result.getId());
        assertEquals("Ashish", result.getName());
    }

    @Test
    void testGetUserById_Success() {
        User user = new User(1L, "Ashish", "ashish@gmail.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);

        assertEquals("Ashish", result.getName());
    }

    @Test
    void testGetUserById_NotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> userService.getUserById(1L));
    }

    @Test
    void testGetAllUsers() {
        when(userRepository.findAll()).thenReturn(List.of(
                new User(1L, "A", "a@gmail.com"),
                new User(2L, "B", "b@gmail.com")
        ));

        List<User> users = userService.getAllUsers();

        assertEquals(2, users.size());
    }
}
