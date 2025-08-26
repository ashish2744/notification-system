package org.learn.strategy.impl;

import org.learn.model.Message;
import org.learn.strategy.SendStrategy;

public class ImmediateSendStrategy implements SendStrategy {

    @Override
    public void send(Message message) {
        System.out.println("Sending immediately: " + message.getContent());
    }
}
