package org.zeeshan.decoratorpattern.basiccategory;

public class MargrettaPizza implements BasePizza {
    @Override
    public int cost() {
        return 300;
    }
}
