package in.coderarmy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    @Autowired
    private PaymentService paymentService;

//    public OrderService(PaymentService paymentService){
//        this.paymentService=paymentService;
//    }
    public void placeOrder(){
        paymentService.pay();
        //call here
        getOrderDetails();
        System.out.println("Order placed");
    }
    public void getOrderDetails(){
        System.out.println("Order details");
    }

}
