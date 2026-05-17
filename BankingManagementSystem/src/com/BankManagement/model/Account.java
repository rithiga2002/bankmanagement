/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.model;

import java.util.ArrayList;

public class Account extends User {

    private final String accountNumber;
    private final int pin;
    private double balance;

    private int wrongPinCount = 0;

    private boolean accountLocked = false;

    private ArrayList<Transaction> transactions =
            new ArrayList<>();

    public Account(String name,
                   String accountNumber,
                   int pin,
                   double balance) {

        super(name);

        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() {

        return accountNumber;
    }

    public int getPin() {

        return pin;
    }

    public double getBalance() {

        return balance;
    }

    public void setBalance(double balance) {

        this.balance = balance;
    }

    public ArrayList<Transaction> getTransactions() {

        return transactions;
    }

    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);
    }

    public int getWrongPinCount() {

        return wrongPinCount;
    }

    public void setWrongPinCount(int wrongPinCount) {

        this.wrongPinCount = wrongPinCount;
    }

    public boolean isAccountLocked() {

        return accountLocked;
    }

    public void setAccountLocked(boolean accountLocked) {

        this.accountLocked = accountLocked;
    }
}
