package org.example.models;

import org.example.models.Account;

public class CurrentAccount extends Account {
    public CurrentAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return 0; // Current accounts typically have no interest
    }
}