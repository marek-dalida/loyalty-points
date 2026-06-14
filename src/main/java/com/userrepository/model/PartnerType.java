package com.userrepository.model;

import lombok.Getter;

import java.math.BigDecimal;

public enum PartnerType {
    ALDI(BigDecimal.valueOf(0.4)),
    BP(BigDecimal.valueOf(0.8)),
    CARREFOUR(BigDecimal.valueOf(0.4)),
    CIRCLE_K(BigDecimal.valueOf(1.6)),
    LIDL(BigDecimal.valueOf(0.4)),
    SHELL(BigDecimal.valueOf(0.8));

    @Getter
    private final BigDecimal pointsMultiplier;

    PartnerType(BigDecimal pointsMultiplier) {
        this.pointsMultiplier = pointsMultiplier;
    }
}
