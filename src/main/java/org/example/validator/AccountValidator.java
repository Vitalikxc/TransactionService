package org.example.validator;

import org.example.exception.InvalidAccountException;
import org.example.model.Account;

import java.util.regex.Matcher;

import static org.example.util.Constants.REGEX_ACCOUNT;
import static org.example.util.Constants.REGEX_ACCOUNT_SUM;

public class AccountValidator {
    public static Account validateAndGetAccount(String text) {
        Matcher matcherAccount = REGEX_ACCOUNT.matcher(text);
        Matcher matcherSum = REGEX_ACCOUNT_SUM.matcher(text);
        if (matcherAccount.find() && matcherSum.find()) {
            return new Account(matcherAccount.group(), Integer.parseInt(matcherSum.group(1)));
        } else {
            throw new InvalidAccountException("Некорректный аккаунт");
        }
    }
}
