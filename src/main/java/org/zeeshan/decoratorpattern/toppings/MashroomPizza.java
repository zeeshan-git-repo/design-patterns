package org.zeeshan.decoratorpattern.toppings;

import org.zeeshan.decoratorpattern.basiccategory.BasePizza;

public class MashroomPizza extends PizzaToppings{
    BasePizza basePizza;

    public MashroomPizza(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public int cost() {
        return decoratedBasePizza.cost() + 60;
    }
}
