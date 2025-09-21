package com.coffeeshop.product;

public class Espresso implements Coffee {

    @Override
    public void brew() {
        System.out.println("Готовим крепкий Эспрессо.");
    }

    @Override
    public String getName() {
        return "Эспрессо";
    }

    @Override
    public double getPrice() {
        return 3.00;
    }
}
