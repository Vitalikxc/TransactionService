package org.example.model;

import java.time.LocalDateTime;

import static org.example.util.Constants.DATE_FORMAT;

public record Transaction(String accountFrom, String accountTo, int transactionSum, String sourceFile) {

    @Override
    public String toString() {
        return LocalDateTime.now().format(DATE_FORMAT) + "|" + sourceFile + "| Перевод с " + accountFrom + " на " +
                accountTo + " " + transactionSum;
    }
}
