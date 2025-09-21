package com.coffeeshop.factory.abstractfactory;

import com.coffeeshop.product.Coffee;

public interface AbstractCoffeeFactory {
    Coffee createEspresso();
    Coffee createLatte();
    Coffee createCappuccino();
}
