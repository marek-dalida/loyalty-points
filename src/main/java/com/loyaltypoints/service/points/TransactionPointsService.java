package com.loyaltypoints.service.points;

import com.loyaltypoints.model.AppUser;
import com.loyaltypoints.model.Transaction;
import com.loyaltypoints.repository.TransactionRepository;
import com.loyaltypoints.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class TransactionPointsService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public BigDecimal calcUserPoints(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        return calcUserPoints(user);
    }

    public BigDecimal calcTransactionPoints(Long transactionId) {
        var transaction = transactionRepository.findById(transactionId).orElseThrow();
        return calcTransactionPoints(transaction);
    }

    private BigDecimal calcUserPoints(AppUser user) {
        return user.getTransactions().stream()
                .map(this::calcTransactionPoints)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }

    public BigDecimal calcTransactionPoints(Transaction transaction) {
        var totalAmount = transaction.getAmount().subtract(transaction.getRefundAmount());
        var partnerMultiplier = transaction.getPartnerType().getPointsMultiplier();
        var userAccMultiplier = transaction.getUser().getAccountType().getValue();
        var totalPointsMultiplier = partnerMultiplier.multiply(userAccMultiplier);
        return totalAmount.multiply(totalPointsMultiplier);
    }
}
