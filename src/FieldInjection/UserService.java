package FieldInjection;

public class UserService {

    // Field Injection
    NotificationServiceF ns;

    public void update(String message) {
        ns.send(message);
    }
}