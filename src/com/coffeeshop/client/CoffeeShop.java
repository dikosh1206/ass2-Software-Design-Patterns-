package com.coffeeshop.client;

import com.coffeeshop.factory.CoffeeFactory;
import com.coffeeshop.factory.SimpleCoffeeFactory;
import com.coffeeshop.factory.abstractfactory.AbstractCoffeeFactory;
import com.coffeeshop.factory.abstractfactory.RegularCoffeeFactory;
import com.coffeeshop.factory.abstractfactory.VeganCoffeeFactory;
import com.coffeeshop.product.Coffee;

public class CoffeeShop {

    public static void run() {
        // ===== Factory Method =====
        System.out.println("--- Factory Method ---");
        CoffeeFactory simpleFactory = new SimpleCoffeeFactory();

        try {
            Coffee espresso = simpleFactory.createCoffee("espresso"); // можно "эспрессо"
            espresso.brew();
            System.out.println("Заказано: " + espresso.getName() + " - $" + espresso.getPrice());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании кофе: " + e.getMessage());
        }

        System.out.println();

        // ===== Abstract Factory =====
        System.out.println("--- Abstract Factory ---");

        AbstractCoffeeFactory veganFactory = new VeganCoffeeFactory();
        Coffee veganLatte = veganFactory.createLatte();
        veganLatte.brew();
        System.out.println("Заказано: " + veganLatte.getName() + " - $" + veganLatte.getPrice());

        System.out.println();

        AbstractCoffeeFactory regularFactory = new RegularCoffeeFactory();
        Coffee regularCappuccino = regularFactory.createCappuccino();
        regularCappuccino.brew();
        System.out.println("Заказано: " + regularCappuccino.getName() + " - $" + regularCappuccino.getPrice());
    }
}
