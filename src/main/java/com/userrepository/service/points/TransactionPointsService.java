package com.userrepository.service.points;

import com.userrepository.model.Transaction;
import com.userrepository.repository.TransactionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class TransactionPointsService implements IPointsService {

    private final TransactionRepository transactionRepository;

    @Override
    public BigDecimal calcPoints(Long id) {
        var transaction = transactionRepository.findById(id).orElseThrow();
        return calcPoints(transaction);
    }

    public BigDecimal calcPoints(Transaction transaction) {
        var totalAmount = transaction.getAmount().subtract(transaction.getRefundAmount());
        var partnerMultiplier = transaction.getPartnerType().getPointsMultiplier();
        var userAccMultiplier = transaction.getUser().getAccountType().getValue();
        var totalPointsMultiplier = partnerMultiplier.multiply(userAccMultiplier);
        return totalAmount.multiply(totalPointsMultiplier);
    }
}
