package org.example.producers;

import org.example.model.CricketEvent;
import org.example.subscriber.Subscriber;

public interface Producer {

    CricketEvent getCricketEvent();
    public void subscribe(Subscriber subscriber);
    public void unsubscribe(Subscriber subscriber);
    public void notifySubscibers();
}
