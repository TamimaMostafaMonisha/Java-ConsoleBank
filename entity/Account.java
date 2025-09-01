package com.mybank.tclk.consolebank.entity;

import java.io.Serializable;


public class Account implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private String name;
    private Double balance;

    public Account(Integer id, String name, Double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" + "id=" + id + ", name=" + name + ", balance=" + balance + '}';
    }
    
    
    public boolean deposit(double amount){
        if(amount > 0){
        balance += amount;
        System.out.println("Deposit successful. New Balance: " + balance);
        return true;   
        } else{
            System.out.println("Invalid deposit amount.");
            return false;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("✅ Withdrawal successful. New Balance: " + balance);
            return true;
        } else {
            System.out.println("❌ Withdrawal failed. Insufficient balance or invalid amount.");
            return false;
        }
    }
    
     public void display(){
        System.out.println("Account ID; " + id + ", Name:" + name + ", Balance: " + balance + "tk");
    }
}   
