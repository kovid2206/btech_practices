package manager;
import com.expense.model.*;
import java.util.ArrayList;

public class TransactionManager{
    private ArrayList<Transaction> transactions=new ArrayList<>();
    public void addTransaction(Transaction t){
        transactions.add(t);
    }
    public void viewTransactions(){
        for(Transaction t:transactions){
            t.displayDetails();
            System.out.println();
        }
    }
}