package com.coffeeshop.product;

public class Latte implements Coffee {

    @Override
    public void brew() {
        System.out.println("Готовим мягкий Латте с молоком.");
    }

    @Override
    public String getName() {
        return "Латте";
    }

    @Override
    public double getPrice() {
        return 4.00;
    }
}
