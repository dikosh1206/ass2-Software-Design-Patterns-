package com.coffeeshop.factory.abstractfactory;

import com.coffeeshop.product.*;

public class RegularCoffeeFactory implements AbstractCoffeeFactory {

    @Override
    public Coffee createEspresso() {
        return new Espresso();
    }

    @Override
    public Coffee createLatte() {
        return new Latte();
    }

    @Override
    public Coffee createCappuccino() {
        return new Cappuccino();
    }
}
