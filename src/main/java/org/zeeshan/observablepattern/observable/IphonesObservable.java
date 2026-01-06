package org.zeeshan.observablepattern.observable;

import org.zeeshan.observablepattern.observer.NotificationObserver;

import javax.management.Notification;
import java.util.ArrayList;
import java.util.List;

public class IphonesObservable implements StocksObservable{
    public List<NotificationObserver> observers = new ArrayList<>();
    public int stocks = 0;
    @Override
    public void addObserver(NotificationObserver observer) {
        observers.add(observer);

    }

    @Override
    public void removeObserver(NotificationObserver observer) {
        observers.remove(observer);

    }

    @Override
    public void notifyObservers() {
        for (NotificationObserver observer : observers) {
            observer.update();
        }

    }

    @Override
    public void setStock(int stocks) {
        this.stocks =  stocks;
        if(this.stocks > 0){
            notifyObservers();
        }
    }
}
