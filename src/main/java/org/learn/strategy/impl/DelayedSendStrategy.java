package org.learn.strategy.impl;

import org.learn.model.Message;
import org.learn.strategy.SendStrategy;

public class DelayedSendStrategy implements SendStrategy {

    @Override
    public void send(Message message) {
        System.out.println("Sending after delay: " + message.getContent());
    }
}
