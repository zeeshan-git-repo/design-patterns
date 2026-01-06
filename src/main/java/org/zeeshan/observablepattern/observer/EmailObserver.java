package org.zeeshan.observablepattern.observer;

import org.zeeshan.observablepattern.observable.StocksObservable;

public class EmailObserver implements NotificationObserver {
    private String email;
    StocksObservable observable;

    public EmailObserver(String email, StocksObservable observable) {
        this.observable = observable;
        this.email = email;
    }

    @Override
    public void update() {
        sendEmail(email, "Stock is available now");
    }
    private void sendEmail(String emailId, String message) {
        System.out.println("Sending email to " + emailId + ": " + message);
    }
}
