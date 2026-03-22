package FieldInjection;

public class SMSNotificationSection implements NotificationServiceF {

    @Override
    public void send(String message) {
        System.out.println("SMS Message: " + message);
    }
}