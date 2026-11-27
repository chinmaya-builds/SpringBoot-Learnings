package in.coderarmy;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.swing.*;

@Component
//@Lazy
//@Scope("prototype")
public class OrderService {
    private  PaymentService paymentService;
    public OrderService(@Lazy PaymentService paymentService){
        this.paymentService=paymentService;
//        System.out.println("OrderService created");
    }
    public void placeOrder(){
        paymentService.pay();
        getOrderDetails();
        System.out.println("Order placed");
    }
    public void getOrderDetails(){
        System.out.println("Order details");
    }
}
