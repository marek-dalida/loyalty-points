package com.userrepository;

import com.userrepository.config.SecurityConfig;
import com.userrepository.controller.UserController;
import com.userrepository.exception.UserAlreadyExistsException;
import com.userrepository.service.jwt.JwtService;
import com.userrepository.service.user.UserService;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private AuthenticationManager authenticationManager;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @MockitoBean
    private JwtService jwtService;

    @Test
    void shouldReturn409WhenUserAlreadyExists() throws Exception {

        doThrow(new UserAlreadyExistsException("Email already in use"))
                .when(userService).registerUser(any());

        String registerUserJson = """
                {
                    "email": "test@exmaple.com",
                    "password": "ABCD1234"
                }
                """;

        mockMvc.perform(post("/api/auth/register")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(registerUserJson))
                .andExpect(status().isConflict());
    }

}
