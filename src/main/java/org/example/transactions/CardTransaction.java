package org.example.transactions;

public class CardTransaction implements TransactionProcessor {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            System.out.println("Processing Card transaction of " + amount);
        } else {
            System.out.println("Invalid amount for Card transaction.");
        }
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("Initiating refund of " + amount + " for Card transaction.");
        return false;
    }
}