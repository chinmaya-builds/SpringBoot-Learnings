package in.coderarmy;


import in.coderarmy.notification.EmailService;
import in.coderarmy.notification.FakeEmailService;
import in.coderarmy.notification.NotificationService;
import in.coderarmy.notification.PopUpNotificationService;

public class Main {
    static void main() {
        NotificationService notification = new EmailService();
        //OrderService order = new OrderService(notification);
        OrderService order = new OrderService();
        order.setNotification(notification);
        order.placeOrder();
    }
}

// A class should ask what it needs and not
//Build everything itself

//IOC --> Inversion of control
