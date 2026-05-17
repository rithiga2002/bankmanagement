/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.main;

import java.util.Scanner;
import com.BankManagement.service.BankService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bank = new BankService();

        while (true) {

            System.out.println(
                    "\n===== BANKING MANAGEMENT SYSTEM ====="
            );

            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bank.createAccount(sc);
                    break;

                case 2:
                    bank.deposit(sc);
                    break;

                case 3:
                    bank.withdraw(sc);
                    break;

                case 4:
                    bank.checkBalance(sc);
                    break;

                case 5:
                    bank.miniStatement(sc);
                    break;

                case 6:
                    System.out.println("Thank You...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
 