/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.util;

public class AccountGenerator {

    static int count = 1000;

    public static String generateAccountNumber() {

        count++;

        return "ACC" + count;
    }
}
