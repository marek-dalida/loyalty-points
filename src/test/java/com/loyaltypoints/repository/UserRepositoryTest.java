package com.loyaltypoints.repository;


import com.loyaltypoints.model.AccountType;
import com.loyaltypoints.model.AppUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldReturnTrueWhenReferralCodeExists() {
        AppUser existingUser = new AppUser();
        existingUser.setEmail("alex@example.com");
        existingUser.setName("Alex Hunter");
        existingUser.setPassword("gaddfasdfasfads");
        existingUser.setAccountType(AccountType.BASIC);

        entityManager.merge(existingUser);

        boolean exists = userRepository.existsByEmail("alex@example.com");

        assertThat(exists).isTrue();
    }

    @Test
    void shouldReturnFalseWhenReferralCodeDoesNotExist() {
        boolean exists = userRepository.existsByEmail("alex@example.com");

        assertThat(exists).isFalse();
    }
}