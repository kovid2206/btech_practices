package com.expense.model;
public abstract class Transaction {
    private int transactionId;
    private double amount;
    private String category,description,date;
    public Transaction(int id,double a,String category,String date,String description){
        transactionId=id;
        amount=a;
        this.category=category;
        this.date=date;
        this.description=description;
    }
    public void displayDetails(){
        System.out.println("Transaction ID:"+transactionId);
        System.out.println("Amount:"+amount);
        System.out.println("Category:"+category);
        System.out.println("Date:"+date);
        System.out.println("Description:"+description);
    }
    public int getTransactionId(){
        return transactionId;
    }
    public double getAmount(){
        return amount;
    }
    public String getCategory(){
        return category;
    }
    public String getDate(){
        return date;
    }
    public String getDescription(){
        return description;
    }
    

    
}

