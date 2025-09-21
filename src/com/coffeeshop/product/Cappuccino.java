package com.coffeeshop.product;

public class Cappuccino implements Coffee {

    @Override
    public void brew() {
        System.out.println("Готовим Капучино с молочной пенкой.");
    }

    @Override
    public String getName() {
        return "Капучино";
    }

    @Override
    public double getPrice() {
        return 4.50;
    }
}
