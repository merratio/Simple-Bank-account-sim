package model;

import java.io.Serializable;

public class Transaction implements Serializable {
    private String type;
    private long accountNumber;
    private float amount;
    private float balance;

    public Transaction(){
        type = "";
        accountNumber = 0L;
        amount = 0f;
        balance = 0f;
    }

    public Transaction(String type, float amount, float balance) {
        this.amount = amount;
        this.type = type;
        this.balance = balance;
    }

    public Transaction(String type, long who, float amount, float balance) {
        this.amount = amount;
        this.type = type;
        this.accountNumber = who;
        this.balance = balance;
    }

    public Transaction(Transaction obj) {
        this.amount = obj.amount;
        this.type = obj.type;
        this.accountNumber = obj.accountNumber;
        this.balance = obj.balance;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "accountNumber=" + accountNumber +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", balance=" + balance +
                '}';
    }
}
