package com.loyaltypoints.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AppUser {
    @Id
    @GeneratedValue
    private Long id;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 20)
    private AccountType accountType;
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 10)
    private UserRole role;
    @OneToMany(mappedBy = "user")
    private final List<Transaction> transactions = new ArrayList<>();

    public AppUser(String email, String password) {
        this.email = email;
        this.password = password;
        this.accountType = AccountType.BASIC;
        this.role = UserRole.USER;
    }

    public void addTransaction(Transaction transaction) {
        Objects.requireNonNull(transaction, "transaction must not be null");
        if (!transactions.contains(transaction)) {
            transactions.add(transaction);
        }
        transaction.assignUser(this);
    }
}