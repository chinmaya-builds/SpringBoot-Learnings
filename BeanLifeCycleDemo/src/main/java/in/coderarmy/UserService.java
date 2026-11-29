package in.coderarmy;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

//@Component("User Bean")
public class UserService implements BeanNameAware, ApplicationContextAware {
    public UserService(){
        System.out.println("Userservice called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is "+name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("ApplicationContext name is  "+applicationContext.getClass());
    }
}


//BeanNameAware,ApplicationContextAware-->Is an Aware Interface
//setBeanName(String name)--> Is a CallBack method directly called by Spring. By using this method we can not change the Bean Name.