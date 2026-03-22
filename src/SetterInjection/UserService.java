package SetterInjection;

public class UserService {
    private NotificationService ns;
    public void  senNotificationService(NotificationService ns)
    {
        this.ns=ns;
    }
    public void update(String message)
    {
        ns.send(message);
    }
}
