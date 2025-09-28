package org.example;

import org.example.model.CricketEvent;
import org.example.producers.CricketData;
import org.example.producers.MatchHighlightData;
import org.example.producers.Producer;
import org.example.subscriber.CommentaryBoardSubscriber;
import org.example.subscriber.RunRateboardSubscriber;
import org.example.subscriber.Subscriber;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        System.out.println("Pub-Sub/Observer Design Pattern");
        CricketEvent cricketEvent = new CricketEvent();
        cricketEvent.setCommentary("first ball");
        cricketEvent.setRuns(15);
        Producer p1 = new CricketData(cricketEvent);
        Producer p2 = new MatchHighlightData(cricketEvent);

        Subscriber s1 = new CommentaryBoardSubscriber(List.of(p1, p2));
        Subscriber s2 = new RunRateboardSubscriber(List.of(p1, p2));
        p1.notifySubscibers();

        p2.unsubscribe(s2);
        p2.notifySubscibers();
    }
}