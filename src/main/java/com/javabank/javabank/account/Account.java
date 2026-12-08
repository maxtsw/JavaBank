package com.javabank.javabank.account;

import java.math.BigDecimal;

public class Account {
    private final String owner;

    Account (String owner) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Owner must not be blank");
        }

        this.owner = owner;
    }

    BigDecimal getBalance() {
        return BigDecimal.ZERO;
    }

    void deposit(BigDecimal amount) {

    }

    String getOwner() {
        return this.owner;
    }
}
