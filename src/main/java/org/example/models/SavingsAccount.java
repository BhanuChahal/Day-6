package org.example.models;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * 0.04 / 12; // 4% annual interest
    }

    // Overloaded methods for cashback
    public void applyCashback(String type) {
        System.out.println("Applying a standard 1% cashback on " + type + " transaction.");
    }

    public void applyCashback(String type, double percent) {
        double cashbackAmount = balance * percent / 100;
        this.balance += cashbackAmount;
        System.out.printf("Applying %.2f%% cashback on %s. New balance: %.2f%n", percent, type, this.balance);
    }
}

