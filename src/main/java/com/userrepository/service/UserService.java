package com.userrepository.service;

import com.userrepository.exception.InvalidReferralCodeException;
import com.userrepository.exception.UserAlreadyExistsException;
import com.userrepository.model.User;
import com.userrepository.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void registerUser(String email, String name, String referralCode) {
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("Email already in use");
        }

        if (userRepository.existsByReferralCode(referralCode)) {
            throw new InvalidReferralCodeException("Referral code has already been claimed");
        }

        // todo jwt

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setName(name);
        newUser.setReferralCode(referralCode);
        userRepository.save(newUser);
    }
}