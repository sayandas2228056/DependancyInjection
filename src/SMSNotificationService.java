import SetterInjection.NotificationService;

public class SMSNotificationService implements NotificationService {
    public void send(String message)
    {
        System.out.println("Message: "+message);
    }
}
