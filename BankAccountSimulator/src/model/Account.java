package model;

import java.util.ArrayList;

public class Account {
    private String name;
    private String address;
    private String email;
    private float balance;
    ArrayList<Transaction> transactionHistory;

    public Account() {
        this.address = "";
        this.email = "";
        this.name = "";
        this.balance = 0f;
        this.transactionHistory = new ArrayList<>();
    }

    public Account(String address, String email, String name, float balance) {
        this.address = address;
        this.email = email;
        this.name = name;
        this.balance = balance;
    }

    public Account(String address, String email, String name, float balance, ArrayList<Transaction> transactionHistory) {
        this.address = address;
        this.email = email;
        this.name = name;
        this.balance = balance;
        this.transactionHistory = transactionHistory;
    }

    public Account(Account acc) {
        this.address = acc.address;
        this.email = acc.email;
        this.name = acc.name;
        this.balance = acc.balance;
        this.transactionHistory = acc.transactionHistory;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void setTransactionHistory(ArrayList<Transaction> transactionHistory) {
        this.transactionHistory = transactionHistory;
    }

    @Override
    public String toString() {
        return "Account{" +
                "address='" + address + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                ", transactionHistory=" + transactionHistory +
                '}';
    }
}
