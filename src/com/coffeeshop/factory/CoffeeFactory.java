package com.coffeeshop.factory;

import com.coffeeshop.product.Coffee;

public interface CoffeeFactory {
    Coffee createCoffee(String type);
}
