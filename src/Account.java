//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.Serializable;

public class Account implements Comparable<Account>, Serializable {
    private static int nextNumber = 101;
    private int number;
    private String owner;
    private double balance;

    public Account(String owner, double balance) {
        this.number = nextNumber++;
        this.owner = owner;
        this.balance = balance;
    }

    public Account(Owner owner, double balance) {
        this(owner.getName(), balance);
    }

    public int getNumber() {
        return this.number;
    }

    public String getOwner() {
        return this.owner;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public boolean canWithdraw(double amount) {
        return this.balance >= amount;
    }

    public void withdraw(double amount) {
        if (!this.canWithdraw(amount)) {
            throw new InsufficientFundsException("Insufficient funds!");
        } else {
            this.balance -= amount;
        }
    }

    public void transfer(Account other, double amount) {
        this.withdraw(amount);
        other.deposit(amount);
    }

    public int compareTo(Account o) {
        return Double.compare(o.balance, this.balance);
    }

    public String toString() {
        return this.number + " | " + this.owner + " : " + this.balance;
    }
}