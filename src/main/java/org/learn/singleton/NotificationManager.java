package org.learn.singleton;

import org.learn.model.Message;
import org.learn.notification.Notification;
import org.learn.observers.NotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class NotificationManager {

    private static volatile NotificationManager instance;

    private final List<NotificationObserver> observers = new ArrayList<>();

    private NotificationManager() {}

    public static NotificationManager getInstance() {
        if(instance == null) {
            synchronized (NotificationManager.class) {
                if (instance == null) instance = new NotificationManager();
            }
        }
        return instance;
    }

    public void registerObserver(NotificationObserver observer) {
        observers.add(observer);
    }

    public void sendNotification(Notification notification, Message message) {
        notification.send(message);
        notifyObservers(message.getContent());
    }

    private void notifyObservers(String content) {
        for (NotificationObserver observer : observers) {
            observer.update(content);
        }
    }
}
