package com;

public class Product {

    private String name;
    private double price;
    private int availableQuantity;

    public Product(String name, double price, int availableQuantity) {
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void reduceStock(int qty) {
        this.availableQuantity -= qty;
    }

    public void increaseStock(int qty) {
        this.availableQuantity += qty;
    }
}

