package org.example.subscriber;

import org.example.producers.Producer;

import java.util.List;

public class CommentaryBoardSubscriber implements Subscriber {

    List<Producer> producers;

    public CommentaryBoardSubscriber(List<Producer> producers){
        this.producers = producers;
        for(Producer producer: producers) {
            producer.subscribe(this);
        }
    }

    @Override
    public void update(Producer producer) {
        System.out.println("In Commentary: " + producer.getCricketEvent().getCommentary());
    }
}
