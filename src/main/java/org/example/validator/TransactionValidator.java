package org.example.validator;

import org.example.exception.InvalidTransactionException;
import org.example.exception.InvalidTransactionSumException;
import org.example.model.Account;

public class TransactionValidator {
    public static void validateTransaction(Account accountFrom, Account accountTo, int sum) {
        if (accountFrom == null || accountTo == null) {
            throw new InvalidTransactionException("Ошибка транкзакции");
        }
        if (accountFrom.getSum() - sum < 0) {
            throw new InvalidTransactionSumException("Неверная сумма перевода");
        }
    }
}
