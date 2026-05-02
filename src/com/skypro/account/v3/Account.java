package com.skypro.account.v3;

public class Account {

    private String name;
    private int balance;

    public Account(String name, int balance) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя пусто!");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс отрицательный");
        }
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс отрицательный");
        }
        this.balance = balance;
    }

    @Override
    public String toString() {
        return name + " имеет " + balance;
    }
}
