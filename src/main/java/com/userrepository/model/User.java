package com.userrepository.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue
    private Long id;

    private String email;
    private String name;
    private String referralCode;
    private AccountType accountType;

    @OneToMany
    List<Transaction> transactions;

    public User(String name, String email, String referralCode, AccountType accountType) {
        this.name = name;
        this.email = email;
        this.referralCode = referralCode;
        this.accountType = accountType;
    }
}