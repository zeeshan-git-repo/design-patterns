package org.zeeshan.observablepattern.observable;

import org.zeeshan.observablepattern.observer.NotificationObserver;

import javax.management.Notification;

public interface StocksObservable {
    void addObserver(NotificationObserver observer);
    void removeObserver(NotificationObserver observer);
    void notifyObservers();
    void setStock(int stcoks);
}
