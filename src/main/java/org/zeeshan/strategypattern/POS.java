package org.zeeshan.strategypattern;

import org.zeeshan.strategypattern.strategies.CardPayStrategy;

public class POS extends PaymentMode {
    public POS() {
        super(new CardPayStrategy());
    }
}
