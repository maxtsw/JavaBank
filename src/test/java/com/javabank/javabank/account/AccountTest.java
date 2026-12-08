package com.javabank.javabank.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = { "", "  ", "\t", "\n" })
    void newAccountThrowsAnErrorWhenNoNameProvided(String owner) {
        assertThrows(IllegalArgumentException.class, () -> new Account(owner));
    }

    @Test
    void depositIncreasesBalance() {
        Account account = new Account("Alice");
        account.deposit(new BigDecimal("50.0"));

        assertEquals(new BigDecimal("50.0"), account.getBalance());
    }
}
