package org.example.service.processor;

import org.example.exception.FilesNotFoundException;
import org.example.exception.InvalidTransactionException;
import org.example.exception.InvalidTransactionSumException;
import org.example.model.Account;
import org.example.model.Transaction;
import org.example.validator.AccountValidator;
import org.example.validator.InputTransactionValidator;
import org.example.validator.TransactionValidator;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.example.util.Constants.SUCCESS_TRANSACTION;

public class TransactionProcessor {

    public static void processInputTransactions() {
        List<String> fileNames = List.of(FileProcessor.getInputTransactionFiles());
        if (!fileNames.isEmpty()) {
            for (String fileName : FileProcessor.getInputTransactionFiles()) {
                String fileText = FileProcessor.getFileText(fileName);
                try {
                    Transaction transaction = InputTransactionValidator.validateAndGet(fileText, fileName);
                    processTransaction(transaction);
                    FileProcessor.recordFileResult(transaction + " " + SUCCESS_TRANSACTION);
                } catch (InvalidTransactionSumException | InvalidTransactionException e) {
                    FileProcessor.recordFileResult(e.getMessage());
                }
                FileProcessor.archiveFiles(fileName);
            }
        } else {
            throw new FilesNotFoundException("Отсутсвуют валидные файлы транзакций");
        }
    }

    private static void processTransaction(Transaction transaction) {
        Map<String, Account> accountsMap = FileProcessor.getAccounts().stream()
                .map(AccountValidator::validateAndGetAccount)
                .collect(Collectors.toMap(Account::getAccountNumber, account -> account));
        Account accountFrom = accountsMap.get(transaction.accountFrom());
        Account accountTo = accountsMap.get(transaction.accountTo());
        TransactionValidator.validateTransaction(accountFrom, accountTo, transaction.transactionSum());
        accountFrom.withdrawSum(transaction.transactionSum());
        accountTo.depositSum(transaction.transactionSum());
        FileProcessor.recordFileAccount(accountsMap.values().stream()
                .map(Account::toString)
                .toList());
    }
}
