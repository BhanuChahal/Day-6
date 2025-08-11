
package org.example;

import org.example.models.Account;
import org.example.models.SavingsAccount;
import org.example.transactions.CardTransaction;
import org.example.transactions.TransactionProcessor;
import org.example.transactions.UPITransaction;
import org.example.utils.AccountType;
import org.example.utils.InterestCalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void printMessages(String... messages) {
        for (String msg : messages) {
            System.out.println(msg);
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Constants and Upcasting/Downcasting ---");
        Account acc = new SavingsAccount("S123", "Alice", 10000);
        acc.printAccountDetails();

        if (acc instanceof SavingsAccount) {
            SavingsAccount sa = (SavingsAccount) acc;
            sa.applyCashback("Groceries", 2.5);
        }

        System.out.println("\n--- Account Types and Benefits ---");
        for (AccountType type : AccountType.values()) {
            switch (type) {
                case SAVINGS:
                    System.out.println("Savings Account offers a balance of " + type.getInterestRate() + "% interest.");
                    break;
                case CURRENT:
                    System.out.println("Current Account offers overdraft facility at a rate of " + type.getInterestRate() + "%.");
                    break;
                case LOAN:
                    System.out.println("Loan Account has a higher interest rate of " + type.getInterestRate() + "%.");
                    break;
            }
        }
        printMessages("\nPrinting all account types:", AccountType.SAVINGS.name(), AccountType.CURRENT.name(), AccountType.LOAN.name());

        System.out.println("\n--- Interest Calculation using Lambdas ---");
        InterestCalculator simpleInterest = (p, r, t) -> (p * r * t) / 100;
        System.out.println("Simple Interest: " + simpleInterest.calculate(5000, 4, 2));

        InterestCalculator compoundInterest = (p, r, t) -> p * Math.pow(1 + r / 100, t) - p;
        System.out.println("Compound Interest: " + compoundInterest.calculate(5000, 4, 2));

        System.out.println("\n--- Varargs Utility ---");
        printMessages("This is the first message.", "This is the second message.", "Third message here.");

        System.out.println("\n--- Stream API on Transactions ---");
        List<TransactionProcessor> transactions = new ArrayList<>();
        transactions.add(new UPITransaction());
        transactions.add(new CardTransaction());
        transactions.add(new UPITransaction());

        System.out.println("Successful refund processors:");
        transactions.stream()
                .filter(t -> t.refund(100))
                .forEach(t -> System.out.println(t.getClass().getSimpleName()));

        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("\nUPI transaction count: " + upiCount);

        System.out.println("\nSorted transaction types:");
        transactions.stream()
                .map(t -> t.getClass().getSimpleName())
                .sorted()
                .forEach(System.out::println);
    }
}