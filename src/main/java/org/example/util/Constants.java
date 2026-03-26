package org.example.util;

import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

public class Constants {
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final String SUCCESS_TRANSACTION = "Успешно";
    public static final String INPUT_PATH = "src/main/resources/input";
    public static final String ARCHIVE_PATH = "src/main/resources/archive";
    public static final String TXT_FORMAT = ".txt";
    public static final String HISTORY_PATH = "src/main/resources/output/history.txt";
    public static final String ACCOUNTS_PATH = "src/main/resources/accounts/accounts.txt";
    public static final Pattern REGEX_FROM_VALID_ACCOUNT = Pattern.compile("(?<=номер счета с:\\s)\\d{5}-\\d{5}");
    public static final Pattern REGEX_TO_VALID_ACCOUNT = Pattern.compile("(?<=номер счета на:\\s)\\d{5}-\\d{5}");
    public static final Pattern REGEX_VALID_SUM = Pattern.compile("(?<=сумма для перевода:\\s)-?\\d+");
    public static final Pattern REGEX_ACCOUNT = Pattern.compile("\\d{5}-\\d{5}");
    public static final Pattern REGEX_ACCOUNT_SUM = Pattern.compile("Сумма:\\s*(\\d+)");
}
