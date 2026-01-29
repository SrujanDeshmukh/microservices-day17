package com.example.demo.service;


import com.example.demo.entity.User;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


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
void testGetUserById_Success() {
User user = new User(1L, "Harshal", "harshal@test.com");
when(userRepository.findById(1L)).thenReturn(Optional.of(user));


User result = userService.getUserById(1L);


assertEquals("Harshal", result.getName());
verify(userRepository, times(1)).findById(1L);
}


@Test
void testGetUserById_NotFound() {
when(userRepository.findById(2L)).thenReturn(Optional.empty());


assertThrows(UserNotFoundException.class,
() -> userService.getUserById(2L));
}
}