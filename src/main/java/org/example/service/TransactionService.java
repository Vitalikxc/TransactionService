package org.example.service;

import org.example.exception.OperationNotFoundException;
import org.example.service.processor.FileProcessor;
import org.example.service.processor.TransactionProcessor;

import java.util.Scanner;

public class TransactionService {

    private static final Scanner scanner = new Scanner(System.in);

    public static void handleOperation() {
        switch (scanner.nextInt()) {
            case 1 -> TransactionProcessor.processInputTransactions();
            case 2 -> FileProcessor.getHistoryFileText().forEach(System.out::println);
            default -> throw new OperationNotFoundException("Операция не найдена");
        }
    }
}
