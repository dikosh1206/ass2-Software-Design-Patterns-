package com.coffeeshop.factory;

import com.coffeeshop.product.*;
import java.util.Locale;

public class SimpleCoffeeFactory implements CoffeeFactory {

    @Override
    public Coffee createCoffee(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Тип кофе не указан");
        }
        String key = type.toLowerCase(Locale.ROOT).trim();

        // поддерживаем русский и английский варианты
        if (key.equals("эспрессо") || key.equals("espresso")) {
            return new Espresso();
        } else if (key.equals("латте") || key.equals("latte")) {
            return new Latte();
        } else if (key.equals("капучино") || key.equals("cappuccino")) {
            return new Cappuccino();
        } else {
            throw new IllegalArgumentException("Неизвестный тип кофе: " + type);
        }
    }
}
