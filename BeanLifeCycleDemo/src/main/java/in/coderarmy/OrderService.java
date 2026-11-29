package in.coderarmy;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final PaymentService paymentService;
    OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    public void placeOrder(){

        System.out.println("Order is placed");

        paymentService.pay();

    }
}
