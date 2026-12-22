package com.expense.main;
import java.util.Scanner;
import com.expense.model.*;

import manager.TransactionManager;

import com.expense.manager.*;
public class Main{
    public static void main(String[] args){
        boolean flag=true;
        Scanner sc=new Scanner(System.in);
        TransactionManager tm=new TransactionManager();
        while(flag){
            System.out.println("===== SMART EXPENSE TRACKER =====\n1. Add Income\n2. Add Expense\n3. View Transactions\n4. Exit\n\nEnter your choice:");
            int a=sc.nextInt();
            switch(a){
                case 1:
                    System.out.print("Enter Transaction ID:");
                    int tid=sc.nextInt();
                    System.out.print("Enter Amount:");
                    double am=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Category:");
                    String c=sc.nextLine();
                    System.out.print("Enter Date:");
                    String date=sc.nextLine();
                    System.out.print("Enter Description:");
                    String des=sc.nextLine();
                    Income i=new Income(tid,am,c,date,des);
                    System.out.println("\nYour entered details are as follows\n");
                    i.displayDetails();
                    tm.addTransaction(i);
                    break;
                case 2:
                    System.out.print("Enter Transaction ID:");
                    int tide=sc.nextInt();
                    System.out.print("Enter Amount:");
                    double ame=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Category:");
                    String ce=sc.nextLine();
                    System.out.print("Enter Date:");
                    String datee=sc.nextLine();
                    System.out.print("Enter Description:");
                    String dese=sc.nextLine();
                    Expense e=new Expense(tide,ame,ce,datee,dese);
                    System.out.println("\nYour entered details are as follows\n");
                    e.displayDetails();
                    tm.addTransaction(e);
                    break;
                case 3:
                     tm.viewTransactions();
                    break;
                case 4:
                    flag=false;
                    break;
            }
        }
 
    }
}