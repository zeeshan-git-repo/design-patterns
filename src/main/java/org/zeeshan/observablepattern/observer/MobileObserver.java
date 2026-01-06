package org.zeeshan.observablepattern.observer;

import org.zeeshan.observablepattern.observable.StocksObservable;

public class MobileObserver implements NotificationObserver{
    StocksObservable observable;
    private String mobileNumber;
    public MobileObserver(String mobileNumber, StocksObservable observable) {
        this.observable = observable;
        this.mobileNumber = mobileNumber;
    }
    @Override
    public void update() {
        sendMessage(mobileNumber, "Stock is available now");
    }
    private void sendMessage(String mobileNumber, String message) {
        System.out.println("Sending message to " + mobileNumber + ": " + message);
    }
}
