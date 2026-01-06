package org.zeeshan.observablepattern;

import org.zeeshan.observablepattern.observable.IphonesObservable;
import org.zeeshan.observablepattern.observable.StocksObservable;
import org.zeeshan.observablepattern.observer.EmailObserver;
import org.zeeshan.observablepattern.observer.MobileObserver;
import org.zeeshan.observablepattern.observer.NotificationObserver;

public class Store {
    public static void main(String[] args) {
        StocksObservable iphoneObservable = new IphonesObservable();

        NotificationObserver emaiObserver1 = new EmailObserver("abc@gmail.com", iphoneObservable);
        NotificationObserver emaiObserver2 = new EmailObserver("zeeshan@gmail.com", iphoneObservable);
        NotificationObserver phoneObserver1 = new MobileObserver("1234567890", iphoneObservable);

        iphoneObservable.addObserver(emaiObserver1);
        iphoneObservable.addObserver(emaiObserver2);
        iphoneObservable.addObserver(phoneObserver1);

        iphoneObservable.setStock(20);
        iphoneObservable.setStock(0);
        iphoneObservable.setStock(10);

    }
}
