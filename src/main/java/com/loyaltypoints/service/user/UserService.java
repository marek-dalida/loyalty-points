package com.loyaltypoints.service.user;

import com.loyaltypoints.dto.RegisterRequest;
import com.loyaltypoints.exception.UserAlreadyExistsException;
import com.loyaltypoints.model.AccountType;
import com.loyaltypoints.model.AppUser;
import com.loyaltypoints.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("Email already in use");
        }

        AppUser newUser = new AppUser();
        newUser.setEmail(request.email());
        newUser.setPassword(passwordEncoder.encode(request.password()));
        newUser.setAccountType(AccountType.BASIC);
        userRepository.save(newUser);
    }
}