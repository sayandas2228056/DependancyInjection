package ContructorInjection;

public class AppMain {
    static void main() {
        NotificationService ns=new EmailNotificationService();
        UserService us=new UserService(ns);
        us.update("Hello From Constructor Injection");
    }
}
