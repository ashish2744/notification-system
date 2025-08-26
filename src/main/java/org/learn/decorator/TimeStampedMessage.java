package org.learn.decorator;

import org.learn.model.Message;

import java.time.LocalDateTime;

public class TimeStampedMessage extends NotificationDecorator{

    public TimeStampedMessage(Message message) {
        super(message);
    }

    @Override
    public String getContent() {
        return message.getContent() + " @ " + LocalDateTime.now();
    }
}
