package in.coderarmy;

import in.coderarmy.payment.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
//    @Autowired-->not recomended
    private PaymentService paymentService ;

//    @Autowired-->Optional
    public OrderService(@Qualifier("cardPayment") PaymentService paymentService){
        this.paymentService=paymentService;
    }

//    @Autowired
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }


    public void placeOrder(){
       paymentService.pay();
       System.out.println("Order placed");
   }
}
