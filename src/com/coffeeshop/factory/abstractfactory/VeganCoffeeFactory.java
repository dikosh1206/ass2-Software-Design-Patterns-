package com.coffeeshop.factory.abstractfactory;

import com.coffeeshop.product.*;

public class VeganCoffeeFactory implements AbstractCoffeeFactory {

    @Override
    public Coffee createEspresso() {
        System.out.println("Используем растительное молоко для Эспрессо.");
        return new Espresso();
    }

    @Override
    public Coffee createLatte() {
        System.out.println("Используем растительное молоко для Латте.");
        return new Latte();
    }

    @Override
    public Coffee createCappuccino() {
        System.out.println("Используем растительное молоко для Капучино.");
        return new Cappuccino();
    }
}
