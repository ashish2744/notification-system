package org.learn.strategy;

import org.learn.model.Message;

public interface SendStrategy {

    void send(Message message);
}
