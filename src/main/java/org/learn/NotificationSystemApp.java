package org.learn;

import org.learn.decorator.EncryptedMessage;
import org.learn.decorator.TimeStampedMessage;
import org.learn.factory.NotificationFactory;
import org.learn.model.Message;
import org.learn.notification.Notification;
import org.learn.observers.impl.AnalyticsObserver;
import org.learn.observers.impl.LoggerObserver;
import org.learn.singleton.NotificationManager;
import org.learn.strategy.impl.ImmediateSendStrategy;

public class NotificationSystemApp {
    public static void main(String[] args) {

        //Base message
        Message baseMessage = () -> "Hello User!";

        Message encrypted = new EncryptedMessage(baseMessage);

        Message decorated = new TimeStampedMessage(encrypted);

        //Create Notification type

        Notification notification = NotificationFactory.createNotification("EMAIL");

        notification.setStrategy(new ImmediateSendStrategy());

        // Singleton manager

        NotificationManager manager = NotificationManager.getInstance();

        manager.registerObserver(new LoggerObserver());
        manager.registerObserver(new AnalyticsObserver());

        manager.sendNotification(notification, decorated);
    }
}