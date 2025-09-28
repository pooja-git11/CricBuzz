package org.example.producers;

import org.example.model.CricketEvent;
import org.example.subscriber.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class CricketData implements Producer {

    public CricketEvent cricketEvent;
    List<Subscriber> subscribers;

    public CricketData(CricketEvent cricketEvent){
        this.cricketEvent = cricketEvent;
        subscribers = new ArrayList<>();
    }

    @Override
    public CricketEvent getCricketEvent() {
        return cricketEvent;
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscibers(){
        for(Subscriber subscriber: subscribers){
            subscriber.update(this);
        }
    }
}
