/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.util;

public class ReceiptGenerator {

    public static void printReceipt(String type,
                                    double amount,
                                    double balance) {

        System.out.println(
                "\n===== TRANSACTION RECEIPT ====="
        );

        System.out.println("Type    : " + type);

        System.out.println("Amount  : Rs." + amount);

        System.out.println("Balance : Rs." + balance);

        System.out.println(
                "==============================="
        );
    }
}