package org.zeeshan.strategypattern;

public class Customer {
    public static void main(String[] args) {
        PaymentMode mode = new POS();
        //PaymentMode mode1 = new Ecommerce();
       // PaymentMode mode2 = new Gpay();
        mode.pay(1000);
    }
}
