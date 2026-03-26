package org.example.model;

public class Account {
    private final String accountNumber;

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getSum() {
        return sum;
    }

    private int sum;

    public Account(String accountNumber, int sum) {
        this.accountNumber = accountNumber;
        this.sum = sum;
    }

    public void depositSum(int value) {
        this.sum = sum + value;
    }

    public void withdrawSum(int value) {
        this.sum = sum - value;
    }

    @Override
    public String toString() {
        return accountNumber + " Сумма: " + sum;
    }
}
