package FieldInjection;

public class Main {

    public static void main(String[] args) {

        // Create UserService object
        UserService user = new UserService();

        // Inject SMS Service
        user.ns = new SMSNotificationSection();
        user.update("Hello via SMS");
    }
}