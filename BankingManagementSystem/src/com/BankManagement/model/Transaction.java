/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.BankManagement.model;

public class Transaction {

    private String type;
    private double amount;

    public Transaction(String type, double amount) {

        this.type = type;
        this.amount = amount;
    }

    public String getType() {

        return type;
    }

    public double getAmount() {

        return amount;
    }
}