package org.example.utils;

public interface Logger {
    default void logInfo(String message) {
        System.out.println(SmartBankConstants.BANK_NAME + " LOG [INFO]: " + message);
    }

    static String format(String message) {
        return "Formatted: " + message.toUpperCase();
    }
}