package com.javabank.javabank.account;

import java.math.BigDecimal;

public class Account {
    private final String owner;
    private BigDecimal balance;

    Account (String owner) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Owner must not be blank");
        }

        this.owner = owner;
        this.balance = BigDecimal.ZERO;
    }

    BigDecimal getBalance() {
        return balance;
    }

    void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    String getOwner() {
        return this.owner;
    }
}
