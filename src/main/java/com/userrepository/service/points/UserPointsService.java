package com.userrepository.service.points;

import com.userrepository.model.AppUser;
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

    public BigDecimal calcPoints(AppUser user) {
        return user.getTransactions().stream()
                .map(transactionPointsService::calcPoints)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }
}
