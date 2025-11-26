package fileUtil;

import model.Transaction;

import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Utility {
    public Utility(){

    }

    public float getLastTransactionBalance(){
        float bal = 0f;
        try(FileInputStream is = new FileInputStream("transactions.ser");
            ObjectInputStream in = new ObjectInputStream(is)){
            ArrayList<Transaction> list = (ArrayList<Transaction>) in.readObject();
            Transaction t = list.get(list.size()-1);
            bal = t.getBalance();

        }catch(IOException | ClassNotFoundException e){
            System.out.println("File does not exist");
        }

        return bal;

    }

    public void addTransToFile(ArrayList<Transaction> list){
        try(FileOutputStream os = new FileOutputStream("transactions.ser");
            ObjectOutputStream out = new ObjectOutputStream(os)){
            out.writeObject(list);

        }catch(IOException e){
            System.out.println("error creating file");
        }

    }
}
