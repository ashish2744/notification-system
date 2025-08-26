package org.learn.observers.impl;

import org.learn.observers.NotificationObserver;

public class AnalyticsObserver implements NotificationObserver {

    @Override
    public void update(String content) {
        System.out.println("AnalyticsObserver: New notification sent with content - " + content);
    }
}
