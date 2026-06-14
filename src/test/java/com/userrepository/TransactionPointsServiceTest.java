package com.userrepository;

import com.userrepository.model.AccountType;
import com.userrepository.model.PartnerType;
import com.userrepository.model.Transaction;
import com.userrepository.model.User;
import com.userrepository.repository.TransactionRepository;
import com.userrepository.service.TransactionPointsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransactionPointsServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionPointsService transactionPointsService;

    @Test
    void shouldCalculateTransactionPoints() {

        User testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("alex@example.com");
        testUser.setName("Alex Hunter");
        testUser.setReferralCode("REF-12345");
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

        var calculatedPoints = transactionPointsService.calcPoints(1L);
        assertNotNull(calculatedPoints);
        assertThat(calculatedPoints).isEqualTo(BigDecimal.valueOf(80.0));
    }
}
