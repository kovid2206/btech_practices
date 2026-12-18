package com.expense.main;
import com.expense.model.*;
class Main{
    public static void main(String[] args){
        Transaction t1=new Income(11111,1100,"received","28/12/2023","Sent by customer");
        Transaction t2=new Expense(11111,1100,"sent","28/12/2023","in due fees");
        t1.displayDetails();
        t2.displayDetails();
    }
}