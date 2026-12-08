package com.javabank.javabank.account;

import java.math.BigDecimal;

public class Account {
    private final String owner;

    Account (String owner) {
        this.owner = owner;
    }

    BigDecimal getBalance() {
        return BigDecimal.ZERO;
    }

    String getOwner() {
        return this.owner;
    }
}
