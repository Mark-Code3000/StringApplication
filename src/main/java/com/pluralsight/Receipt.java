package com.pluralsight;

public class Receipt {

    public static void main(String[] args) {
        //create variables for an item name and an item price
        String itemName = "sandwiches";
        double itemPrice = 3.99;

        //create a quantity variable
        int quantity = 4;


        //print out a sentence describing what we bought, how many, and the price,
        System.out.println("I bought " + quantity + " " + itemName + " for $" + itemPrice * quantity);




    }



}
