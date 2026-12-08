package com.javabank.javabank.account;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AccountTest {
    @Test
    void newAccountHasZeroBalance() {
        Account account = new Account("Alice");
        assertEquals(BigDecimal.ZERO, account.getBalance());
    }

    @Test
    void newAccountKeepsItsOwnerName() {
        Account account = new Account("Alice");
        assertEquals("Alice", account.getOwner());
    }
}
