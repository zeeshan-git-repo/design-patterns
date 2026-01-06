package org.zeeshan.decoratorpattern;

import org.zeeshan.decoratorpattern.basiccategory.BasePizza;
import org.zeeshan.decoratorpattern.basiccategory.MargrettaPizza;
import org.zeeshan.decoratorpattern.basiccategory.VegPizza;
import org.zeeshan.decoratorpattern.toppings.ExtraCheesePizza;
import org.zeeshan.decoratorpattern.toppings.MashroomPizza;

public class Order {
    public static void main(String[] args) {

        BasePizza cheesePizza = new ExtraCheesePizza(new MargrettaPizza());
        BasePizza vegPizza = new ExtraCheesePizza(new VegPizza());
        BasePizza mashroomPizza = new MashroomPizza(new ExtraCheesePizza(new MargrettaPizza()));

        System.out.println("Total cost: " + cheesePizza.cost());
        System.out.println("Total cost: " + vegPizza.cost());
        System.out.println("Total cost: " + mashroomPizza.cost());

    }
}
