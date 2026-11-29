package in.coderarmy;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.lang.classfile.attribute.SourceDebugExtensionAttribute;

@Component
//@Lazy
//@Scope("prototype")
public class PaymentService {
//    public PaymentService(){
//        System.out.println("PaymentService Created");
//    }
    public void pay(){
        System.out.println("Payment successful");
    }
}
