package in.coderarmy.SpringBootApplicationProperties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootApplicationPropertiesApplication {

	public static void main(String[] args) {
		ApplicationContext context=
				SpringApplication.run(SpringBootApplicationPropertiesApplication.class, args);
//		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
		//paymentGateway.print();

//		System.out.println(paymentGateway.getType());
//		System.out.println(paymentGateway.getRetryCount());
//		System.out.println(paymentGateway.isEnabled());
//		System.out.println(paymentGateway.getTimeout());



	}

}
//application.properties