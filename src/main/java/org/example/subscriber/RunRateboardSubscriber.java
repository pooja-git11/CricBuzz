package org.example.subscriber;

import org.example.producers.Producer;

import java.util.List;

public class RunRateboardSubscriber implements Subscriber {

    List<Producer> producers;

    public RunRateboardSubscriber(List<Producer> producers){
        this.producers = producers;
        for(Producer producer: producers)
            producer.subscribe(this);
    }

    @Override
    public void update(Producer producer) {
        System.out.println("In Run Rate board Subscriber: "+ producer.getCricketEvent().getRuns());
    }
}
