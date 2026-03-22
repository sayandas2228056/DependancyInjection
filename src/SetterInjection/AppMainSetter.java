package SetterInjection;

public class AppMainSetter {
    static void main() {
        UserService user=new UserService();
        user.senNotificationService(new EmailNotificationService());
        user.update("Hello via Setter DI");
    }
}
