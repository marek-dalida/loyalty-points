package com.userrepository;

import com.userrepository.exception.UserAlreadyExistsException;
import com.userrepository.repository.UserRepository;
import com.userrepository.service.UserService;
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


        assertThrows(UserAlreadyExistsException.class, () -> {
            userService.registerUser(existingEmail, "John Doe", "ABC1234");
        });
    }
}