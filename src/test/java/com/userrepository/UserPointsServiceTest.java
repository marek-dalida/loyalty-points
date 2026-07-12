package com.userrepository;

import com.userrepository.model.AccountType;
import com.userrepository.model.PartnerType;
import com.userrepository.model.Transaction;
import com.userrepository.model.User;
import com.userrepository.repository.TransactionRepository;
import com.userrepository.repository.UserRepository;
import com.userrepository.service.TransactionPointsService;
import com.userrepository.service.UserPointsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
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
public class UserPointsServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private TransactionRepository transactionRepository;

    private TransactionPointsService transactionPointsService;
    private UserPointsService userPointsService;

    @BeforeEach
    void setUp() {
        transactionPointsService = Mockito.spy(new TransactionPointsService(transactionRepository));

        userPointsService = new UserPointsService(transactionPointsService, userRepository);
    }

    @Test
    void shouldCalculateUserPoints() {

        User testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("tom@example.com");
        testUser.setName("Tom Smith");
        testUser.setReferralCode("REF-78211");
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

        var calculatedPoints = userPointsService.calcPoints(testUser.getId());
        assertNotNull(calculatedPoints);
        assertThat(calculatedPoints).isEqualTo(BigDecimal.valueOf(120.0));

    }
}
