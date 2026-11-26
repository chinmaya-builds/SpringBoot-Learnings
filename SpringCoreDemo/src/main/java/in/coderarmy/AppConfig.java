package in.coderarmy;

import in.coderarmy.payment.CardPayment;
import in.coderarmy.payment.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("in.coderarmy")
public class AppConfig {
    @Bean
    public User createUser(){
        return new User("Chinmaya",24);
    }

//    @Bean
//    public PaymentService createCardPayment(){
//        return new CardPayment();
//    }

   // @Bean
//    public PaymentService createUpiPayment(){
//        return new UpiPayment();
//    }

//    @Bean
//    public OrderService createOrderService(PaymentService paymentService){
//        return new OrderService(paymentService);
//    }

    //@Bean
//    public OrderService createOrderService(){
//        PaymentService payment = createCardPayment();
//        OrderService order = new OrderService();
//        order.setPaymentService(payment);
//
//        return order;
//    }

}
