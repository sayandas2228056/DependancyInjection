package ContructorInjection;

public class UserService {
    NotificationService ns;
    public UserService(NotificationService ns)
    {
        this.ns=ns;
    }
    public void update(String message)
    {
        ns.send(message);
    }
}
