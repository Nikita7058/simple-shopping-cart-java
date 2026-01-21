package com;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
	
    private List<CartItem> cartItems = new ArrayList<>();
    private static final double TAX_RATE = 0.05;

    public void addItem(Product product, int qty) {

        if (qty > product.getAvailableQuantity()) {
            System.out.println("Cannot add beyond available stock");
            return;
        }

        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.increaseQuantity(qty);
                product.reduceStock(qty);
                return;
            }
        }

        cartItems.add(new CartItem(product, qty));
        product.reduceStock(qty);
    }

    public void removeItem(String productName) {

        Iterator<CartItem> iterator = cartItems.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            if (item.getProduct().getName().equals(productName)) {
                item.getProduct().increaseStock(item.getQuantity());
                iterator.remove();
                return;
            }
        }
    }

    public void increaseQuantity(String productName, int qty) {

        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(productName)) {

                if (qty <= item.getProduct().getAvailableQuantity()) {
                    item.increaseQuantity(qty);
                    item.getProduct().reduceStock(qty);
                } else {
                    System.out.println("Not enough stock available");
                }
                return;
            }
        }
    }

    public void decreaseQuantity(String productName, int qty) {

        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(productName)) {

                if (qty >= item.getQuantity()) {
                    removeItem(productName);
                } else {
                    item.decreaseQuantity(qty);
                    item.getProduct().increaseStock(qty);
                }
                return;
            }
        }
    }
    public double calculateSubtotal() {
        double subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getItemTotal();
        }
        return subtotal;
    }

    public double calculateTax() {
        return calculateSubtotal() * TAX_RATE;
    }

    public double calculateFinalAmount() {
        return calculateSubtotal() + calculateTax();
    }

    public void printCart() {
        System.out.println("\n--- Shopping Cart ---");

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        for (CartItem item : cartItems) {
            System.out.println(
                item.getProduct().getName() +
                " | Qty: " + item.getQuantity() +
                " | Total: " + item.getItemTotal()
            );
        }

        System.out.println("************************");
        System.out.println("Subtotal: " + calculateSubtotal());
        System.out.println("Tax (5%): " + calculateTax());
        System.out.println("Final Amount: " + calculateFinalAmount());
    }

}
