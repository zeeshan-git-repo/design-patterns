package org.zeeshan.strategypattern;

import org.zeeshan.strategypattern.strategies.NetbankingPayStrategy;

public class Ecommerce extends PaymentMode{
    public Ecommerce() {
        super(new NetbankingPayStrategy());
    }
}
