package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class transaction {

    String category;
    int amount;

    public transaction(String category, int amount){
        this.category = category;
        this.amount=amount;
    }

    public String getCategory(){
        return this.category;
    }

    public int getAmount(){
        return this.amount;
    }
    
}

public class question3 {

    public static void main(String[] args) {
      
        List<transaction> transactions = new ArrayList<>();
        transactions.add(new transaction("food", 100));
        transactions.add(new transaction("entertainment", 200));
        transactions.add(new transaction("food", 150));   
        transactions.add(new transaction("transportation", 50));
        transactions.add(new transaction("entertainment", 300));
        transactions.add(new transaction("food", 200));

        //group transactions by category and get the total amount for each category
        Map<String, Integer> ans1=transactions.stream().collect(Collectors.groupingBy(transaction->transaction.getCategory(),Collectors.summingInt(transaction->transaction.getAmount())));
        System.err.println(ans1);

    }
}
