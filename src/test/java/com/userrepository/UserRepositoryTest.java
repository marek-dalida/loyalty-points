package com.userrepository;


import com.userrepository.model.User;
import com.userrepository.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldReturnTrueWhenReferralCodeExists() {
        User existingUser = new User();
        existingUser.setEmail("alex@example.com");
        existingUser.setName("Alex Hunter");
        existingUser.setReferralCode("REF-12345");

        entityManager.persistAndFlush(existingUser);

        boolean exists = userRepository.existsByReferralCode("REF-12345");

        assertThat(exists).isTrue();
    }

    @Test
    void shouldReturnFalseWhenReferralCodeDoesNotExist() {
        boolean exists = userRepository.existsByReferralCode("REF-99999");

        assertThat(exists).isFalse();
    }
}