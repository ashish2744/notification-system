package org.learn.observers.impl;

import org.learn.observers.NotificationObserver;

public class LoggerObserver implements NotificationObserver {

    @Override
    public void update(String content) {
       System.out.println("LoggerObserver: New notification sent with content - " + content);
    }
}
