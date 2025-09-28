package org.example.subscriber;

import org.example.producers.Producer;

public interface Subscriber {

    void update(Producer producer);
}
