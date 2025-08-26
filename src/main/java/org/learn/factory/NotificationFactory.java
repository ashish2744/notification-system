package org.learn.factory;

import org.learn.notification.EmailNotification;
import org.learn.notification.Notification;
import org.learn.notification.PushNotification;
import org.learn.notification.SMSNotification;

public class NotificationFactory {

    public static Notification createNotification(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SMSNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknown type : " + type);
        };
    }
}
