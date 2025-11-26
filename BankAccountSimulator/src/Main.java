import fileUtil.Utility;
import model.Account;
import model.Transaction;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Utility utility = new Utility();
        Account acc = new Account("123 may rd", "oc@gmail.com","Oconnor", 10000.00f);
        ArrayList<Transaction> transactions = new ArrayList<>();

        System.out.println("Welcome Back to your Account");
        System.out.println("what transaction would you like to take");
        System.out.println("1. Deposit");
        System.out.println("2. withdraw");
        System.out.println("3. transfer");
        System.out.println("4. check balance");
        int action = input.nextInt();

        switch (action){
            case 1:
                System.out.println("Enter the amount you want to deposit");
                float amount = input.nextFloat();
                float bal = acc.getBalance() + amount;
                Transaction trans = new Transaction("Deposit",amount, bal);
                transactions.add(trans);
                utility.addTransToFile(transactions);
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                System.out.println("Balance: $" + utility.getLastTransactionBalance());
                break;
            default:
                break;
        }
    }
}