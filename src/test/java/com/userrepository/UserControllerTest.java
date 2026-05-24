package com.userrepository;

import com.userrepository.controller.UserController;
import com.userrepository.exception.UserAlreadyExistsException;
import com.userrepository.service.UserService;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void shouldReturn409WhenUserAlreadyExists() throws Exception {
        doThrow(new UserAlreadyExistsException("Email already in use"))
                .when(userService).registerUser(anyString(), anyString(), anyString());

        String userJson = """
                {
                    "email": "test@exmaple.com",
                    "name": "John Doe",
                    "referralCode": "ABC1234"
                }
                """;

        mockMvc.perform(post("/api/users")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content(userJson))
                .andExpect(status().isConflict());
    }

}
