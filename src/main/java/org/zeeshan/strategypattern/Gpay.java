package org.zeeshan.strategypattern;

import org.zeeshan.strategypattern.strategies.UPIPayStrategy;

public class Gpay extends PaymentMode{
    public Gpay() {
        super(new UPIPayStrategy());
    }
}
