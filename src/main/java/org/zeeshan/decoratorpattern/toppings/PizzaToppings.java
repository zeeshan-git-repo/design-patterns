package org.zeeshan.decoratorpattern.toppings;

import org.zeeshan.decoratorpattern.basiccategory.BasePizza;

public abstract class PizzaToppings implements BasePizza {
    protected BasePizza decoratedBasePizza;
    public PizzaToppings(BasePizza pizza) {
        this.decoratedBasePizza = pizza;
    }

    @Override
    public int cost(){
        return this.decoratedBasePizza.cost();
    };

}
