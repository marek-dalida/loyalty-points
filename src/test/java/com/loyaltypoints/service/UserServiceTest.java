package com.loyaltypoints.service;

import com.loyaltypoints.dto.RegisterRequest;
import com.loyaltypoints.exception.UserAlreadyExistsException;
import com.loyaltypoints.repository.UserRepository;
import com.loyaltypoints.service.user.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldThrowExceptionWhenEmailExists() {

        String existingEmail = "test@example.com";
        when(userRepository.existsByEmail(existingEmail)).thenReturn(true);

        var registerReq = new RegisterRequest(existingEmail, "ABC1234");
        assertThrows(UserAlreadyExistsException.class, () -> {
            userService.registerUser(registerReq);
        });
    }
}