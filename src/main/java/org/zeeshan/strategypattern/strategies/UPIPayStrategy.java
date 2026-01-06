package org.zeeshan.strategypattern.strategies;

public class UPIPayStrategy implements PayStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}
