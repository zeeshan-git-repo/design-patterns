package org.zeeshan.decoratorpattern.toppings;

import org.zeeshan.decoratorpattern.basiccategory.BasePizza;

public class ExtraCheesePizza extends PizzaToppings{
    BasePizza basePizza;

    public ExtraCheesePizza(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public int cost() {
        return decoratedBasePizza.cost() + 50;
    }
}
