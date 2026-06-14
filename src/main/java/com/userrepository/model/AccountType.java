package com.userrepository.model;

import lombok.Getter;

import java.math.BigDecimal;

public enum AccountType {
    BASIC(BigDecimal.valueOf(1)),
    PREMIUM(BigDecimal.valueOf(2));

    @Getter
    private final BigDecimal value;

    AccountType(BigDecimal value) {
        this.value = value;
    }
}
