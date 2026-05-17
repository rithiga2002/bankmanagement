/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.security;

public class FraudDetectionService {

    public static boolean isSuspicious(double amount) {

        return amount >= 50000;
    }
}
