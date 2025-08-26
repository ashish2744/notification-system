package org.learn.notification;

import org.learn.model.Message;
import org.learn.strategy.SendStrategy;

public abstract class Notification {

    protected SendStrategy strategy;

    public void setStrategy(SendStrategy strategy) {
        this.strategy = strategy;
    }

    public void send(Message message) {
        if (message != null) {
            strategy.send(message);
        } else {
            System.err.println("No strategy defined");
        }
    }
}
