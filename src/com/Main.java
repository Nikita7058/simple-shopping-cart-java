package com;

public class Main {

    public static void main(String[] args) {

       
        Product laptop = new Product("Laptop", 50000, 5);
        Product phone = new Product("Phone", 20000, 10);

     
        ShoppingCart cart = new ShoppingCart();

       
        cart.addItem(laptop, 1);
        cart.addItem(phone, 2);

        cart.increaseQuantity("Phone", 1);
        cart.decreaseQuantity("Laptop", 1);

       
        cart.printCart();
    }
}

