package org.zeeshan.strategypattern.strategies;

public class CardPayStrategy implements PayStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Card.");
    }
}
