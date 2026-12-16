package com.loyaltypoints.model;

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
public class AppUser {
    @OneToMany(mappedBy = "user")
    List<Transaction> transactions;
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
    @Column(name = "role", length = 10)
    private UserRole role;

    public AppUser(String email, String password) {
        this.email = email;
        this.password = password;
        this.accountType = AccountType.BASIC;
        this.role = UserRole.USER;
    }
}