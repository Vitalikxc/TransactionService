package org.example.service.processor;

import org.example.exception.FileProcessingException;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import static org.example.util.Constants.*;

public class FileProcessor {

    public static String[] getInputTransactionFiles() {
        File folder = new File(INPUT_PATH);
        return folder.list(((dir, name) -> name.endsWith(TXT_FORMAT)));
    }

    public static String getFileText(String fileName) {
        try {
            return Files.readAllLines(Path.of(INPUT_PATH, fileName)).toString();
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка чтения файла");
        }
    }

    public static void recordFileResult(String archiveTransactionText) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(HISTORY_PATH, true))) {
            writer.write(archiveTransactionText);
            writer.newLine();
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка записи в файл");
        }
    }

    public static void archiveFiles(String fileName) {
        Path source = Paths.get(INPUT_PATH, fileName);
        Path target = Paths.get(ARCHIVE_PATH, fileName);
        try {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка архивации файлов");
        }
    }

    public static List<String> getHistoryFileText() {
        try {
            return Files.readAllLines(Paths.get(HISTORY_PATH));
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка чтения файла");
        }
    }

    public static void recordFileAccount(List<String> text) {
        try {
            Files.write(Paths.get(ACCOUNTS_PATH), text);
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка записи в файл");
        }
    }

    public static List<String> getAccounts() {
        try {
            return Files.readAllLines(Paths.get(ACCOUNTS_PATH));
        } catch (IOException e) {
            throw new FileProcessingException("Ошибка чтения файла");
        }
    }
}
