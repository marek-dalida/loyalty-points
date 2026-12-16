package com.loyaltypoints.service;

import com.loyaltypoints.model.AccountType;
import com.loyaltypoints.model.AppUser;
import com.loyaltypoints.model.PartnerType;
import com.loyaltypoints.model.Transaction;
import com.loyaltypoints.repository.TransactionRepository;
import com.loyaltypoints.repository.UserRepository;
import com.loyaltypoints.service.points.TransactionPointsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransactionPointsServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TransactionPointsService transactionPointsService;

    @Test
    void shouldCalculateTransactionPoints() {

        AppUser testUser = new AppUser();
        testUser.setId(1L);
        testUser.setEmail("alex@example.com");
        testUser.setName("Alex Hunter");
        testUser.setAccountType(AccountType.BASIC);

        var testTransaction = Transaction.builder()
                .id(1L)
                .transactionDate(new Date())
                .user(testUser)
                .amount(BigDecimal.valueOf(100))
                .refundAmount(BigDecimal.ZERO)
                .partnerType(PartnerType.SHELL)
                .build();

        when(transactionRepository.findById(anyLong())).thenReturn(Optional.of(testTransaction));

        var calculatedPoints = transactionPointsService.calcTransactionPoints(1L);
        assertNotNull(calculatedPoints);
        assertThat(calculatedPoints).isEqualTo(BigDecimal.valueOf(80.0));
    }

    @Test
    void shouldCalculateUserPoints() {

        AppUser testUser = new AppUser();
        testUser.setId(1L);
        testUser.setEmail("tom@example.com");
        testUser.setName("Tom Smith");
        testUser.setAccountType(AccountType.BASIC);

        var testTransaction = Transaction.builder()
                .id(1L)
                .transactionDate(new Date())
                .user(testUser)
                .amount(BigDecimal.valueOf(120))
                .refundAmount(BigDecimal.ZERO)
                .partnerType(PartnerType.BP)
                .build();

        var testTransaction2 = Transaction.builder()
                .id(2L)
                .transactionDate(new Date())
                .user(testUser)
                .amount(BigDecimal.valueOf(100))
                .refundAmount(BigDecimal.valueOf(40))
                .partnerType(PartnerType.ALDI)
                .build();

        testUser.setTransactions(List.of(testTransaction, testTransaction2));

        when(userRepository.findById(anyLong())).thenReturn(Optional.of(testUser));

        var calculatedPoints = transactionPointsService.calcUserPoints(testUser.getId());
        assertNotNull(calculatedPoints);
        assertThat(calculatedPoints).isEqualTo(BigDecimal.valueOf(120.0));

    }
}
