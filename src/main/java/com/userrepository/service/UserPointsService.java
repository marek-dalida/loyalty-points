package com.userrepository.service;

import com.userrepository.model.User;
import com.userrepository.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class UserPointsService implements IPointsService {

    private final TransactionPointsService transactionPointsService;
    private final UserRepository userRepository;

    @Override
    public BigDecimal calcPoints(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        return calcPoints(user);
    }

    public BigDecimal calcPoints(User user) {
        return user.getTransactions().stream()
                .map(transactionPointsService::calcPoints)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }
}
