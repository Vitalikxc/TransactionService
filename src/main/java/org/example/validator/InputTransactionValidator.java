package org.example.validator;

import org.example.exception.InvalidTransactionException;
import org.example.exception.InvalidTransactionSumException;
import org.example.model.Transaction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

import static org.example.util.Constants.*;

public class InputTransactionValidator {

    public static Transaction validateAndGet(String text, String fileName) {
        List<String> errors = new ArrayList<>();
        Matcher matcherFrom = REGEX_FROM_VALID_ACCOUNT.matcher(text);
        Matcher matcherTo = REGEX_TO_VALID_ACCOUNT.matcher(text);
        Matcher matcherSum = REGEX_VALID_SUM.matcher(text);
        if (!matcherFrom.find() || !matcherTo.find()) {
            errors.add("Невалидные номера аккаунтов");
        }
        if (!matcherSum.find()) {
            errors.add("Некорректная сумма");
        }
        if (Integer.parseInt(matcherSum.group()) < 0) {
            throw new InvalidTransactionSumException(new Transaction(matcherFrom.group(), matcherTo.group(),
                    Integer.parseInt(matcherSum.group()), fileName) + " Неверная сумма");
        }
        if (errors.isEmpty()) {
            return new Transaction(matcherFrom.group(), matcherTo.group(),
                    Integer.parseInt(matcherSum.group()), fileName);
        }else {
            throw new InvalidTransactionException( LocalDateTime.now().format(DATE_FORMAT) + "|" + fileName + "| Невалидный номер аккаунта");
        }
    }
}
