package in.coderarmy;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        //get bean by id/name
        //OrderService order = (OrderService)context.getBean("orderService");

        //get bean by type(It works when there is unique bean)
        //OrderService orderService = context.getBean(OrderService.class);

//        OrderService orderService = context.getBean("orderService",OrderService.class);
//        orderService.placeOrder();
        UserService userService = context.getBean("userService",UserService.class);
        context.close();

    }
}
//PaymentService paymentService = context.getBean("paymentService",PaymentService.class);
//        //paymentService.pay();