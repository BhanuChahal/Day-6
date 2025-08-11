package org.example.transactions;

public class UPITransaction implements TransactionProcessor {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            System.out.println("Processing UPI transaction of " + amount);
        } else {
            System.out.println("Invalid amount for UPI transaction.");
        }
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("Initiating refund of " + amount + " for UPI transaction.");
        return true;
    }
}
