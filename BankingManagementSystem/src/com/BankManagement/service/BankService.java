/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.BankManagement.model.Account;
import com.BankManagement.model.Transaction;
import com.BankManagement.util.AccountGenerator;
import com.BankManagement.util.ReceiptGenerator;
import com.BankManagement.security.FraudDetectionService;

public class BankService {

    ArrayList<Account> accountList = new ArrayList<>();

    public void createAccount(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Create 4 Digit PIN : ");
        int pin = sc.nextInt();

        String accountNumber =
                AccountGenerator.generateAccountNumber();

        Account account =
                new Account(name,
                            accountNumber,
                            pin,
                            0);

        accountList.add(account);

        System.out.println("\nAccount Created Successfully");

        System.out.println("Account Number : "
                + accountNumber);
    }

    public void deposit(Scanner sc) {

        System.out.print("Enter Account Number : ");
        String accNo = sc.next();

        Account account = findAccount(accNo);

        if (account == null) {

            System.out.println("Account Not Found");
            return;
        }

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        account.setBalance(
                account.getBalance() + amount
        );

        account.addTransaction(
                new Transaction("Deposit", amount)
        );

        ReceiptGenerator.printReceipt(
                "Deposit",
                amount,
                account.getBalance()
        );

        System.out.println(
                "Amount Deposited Successfully"
        );
    }

    public void withdraw(Scanner sc) {

        System.out.print("Enter Account Number : ");
        String accNo = sc.next();

        Account account = findAccount(accNo);

        if (account == null) {

            System.out.println("Account Not Found");
            return;
        }

        if (account.isAccountLocked()) {

            System.out.println(
                    "Account Locked Due To Fraud Activity"
            );

            return;
        }

        System.out.print("Enter PIN : ");
        int pin = sc.nextInt();

        if (account.getPin() != pin) {

            account.setWrongPinCount(
                    account.getWrongPinCount() + 1
            );

            System.out.println("Invalid PIN");

            if (account.getWrongPinCount() >= 3) {

                account.setAccountLocked(true);

                System.out.println(
                        "Account Locked"
                );
            }

            return;
        }

        account.setWrongPinCount(0);

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        if (amount > account.getBalance()) {

            System.out.println(
                    "Insufficient Balance"
            );

            return;
        }

        if (FraudDetectionService
                .isSuspicious(amount)) {

            System.out.println(
                    "ALERT : Suspicious Transaction"
            );
        }

        account.setBalance(
                account.getBalance() - amount
        );

        account.addTransaction(
                new Transaction("Withdraw", amount)
        );

        ReceiptGenerator.printReceipt(
                "Withdraw",
                amount,
                account.getBalance()
        );

        System.out.println(
                "Withdrawal Successful"
        );
    }

    public void checkBalance(Scanner sc) {

        System.out.print("Enter Account Number : ");
        String accNo = sc.next();

        Account account = findAccount(accNo);

        if (account == null) {

            System.out.println("Account Not Found");
            return;
        }

        System.out.print("Enter PIN : ");
        int pin = sc.nextInt();

        if (account.getPin() != pin) {

            System.out.println("Invalid PIN");
            return;
        }

        System.out.println(
                "Current Balance : Rs."
                + account.getBalance()
        );
    }

    public void miniStatement(Scanner sc) {

        System.out.print("Enter Account Number : ");
        String accNo = sc.next();

        Account account = findAccount(accNo);

        if (account == null) {

            System.out.println("Account Not Found");
            return;
        }

        System.out.println(
                "\n===== MINI STATEMENT ====="
        );

        for (Transaction t :
                account.getTransactions()) {

            System.out.println(
                    t.getType()
                    + " : Rs."
                    + t.getAmount()
            );
        }
    }

    public Account findAccount(String accNo) {

        for (Account acc : accountList) {

            if (acc.getAccountNumber()
                    .equals(accNo)) {

                return acc;
            }
        }

        return null;
    }
}