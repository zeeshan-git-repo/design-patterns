package org.zeeshan.strategypattern;

import org.zeeshan.strategypattern.strategies.PayStrategy;

public class PaymentMode {
    PayStrategy payStrategy;
    public PaymentMode(PayStrategy payStrategy) {
        this.payStrategy = payStrategy;
    }
    public void pay(int amount) {
        payStrategy.pay(amount);
    }
}
