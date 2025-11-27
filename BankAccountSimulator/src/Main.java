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
        Account acc = new Account("123 may rd", "oc@gmail.com", "Oconnor", utility.getLastTransactionBalance());
        ArrayList<Transaction> transactions = new ArrayList<>();
        boolean con = true; //continue running program

        do {
            System.out.println("Welcome Back to your Account");
            System.out.println("what transaction would you like to take");
            System.out.println("1. Deposit");
            System.out.println("2. withdraw");
            System.out.println("3. transfer");
            System.out.println("4. check balance");
            int action = input.nextInt();

            switch (action) {
                case 1:
                    System.out.println("Enter the amount you want to deposit");
                    float amount = input.nextFloat();
                    float bal = acc.getBalance() + amount;
                    acc.setBalance(bal);
                    Transaction trans = new Transaction("Deposit", amount, bal);
                    transactions.add(trans);
                    utility.addTransToFile(transactions);
                    break;
                case 2:
                    System.out.println("Enter the amount you want to withdraw");
                    float amountW = input.nextFloat();

                    if (amountW > acc.getBalance()) {
                        System.out.println("Not enough in the account for this transaction");
                        break;
                    }
                    float balW = acc.getBalance() - amountW;
                    acc.setBalance(balW);
                    Transaction transW = new Transaction("Deposit", amountW, balW);
                    transactions.add(transW);
                    utility.addTransToFile(transactions);
                    break;
                case 3:
                    System.out.println("Enter the account number you want to transfer to");
                    long accN = input.nextLong();
                    System.out.println("Enter the amount you want to transfer");
                    float amountT = input.nextFloat();

                    if (amountT > acc.getBalance()) {
                        System.out.println("Not enough in the account for this transaction");
                        break;
                    }
                    float balT = acc.getBalance() - amountT;
                    acc.setBalance(balT);
                    Transaction transT = new Transaction("Deposit", accN, amountT, balT);
                    transactions.add(transT);
                    utility.addTransToFile(transactions);
                    break;
                case 4:
                    System.out.println("Balance: $" + utility.getLastTransactionBalance());
                    break;
                default:
                    System.out.println("Invalid action. Try again");
                    break;
            }

            String ans;
            do {
                System.out.println("Do you want to perform another transaction (y/n)");
                ans = input.next();

            } while (!ans.equals("y") && !ans.equals("n"));

            if (ans.equals("n")) {
                con = false;
            }

        } while (con == true);
    }
}