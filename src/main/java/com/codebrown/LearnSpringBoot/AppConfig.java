package com.codebrown.LearnSpringBoot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    PaymentService paymentService() {
        // defining how PaymentService bean will be created
        // this will now take priority over SpringBoot's way of creating bean
        // now @Component is not needed in PaymentService class
        // can also contain some more logic if needed
        return new PaymentService();
    }

    @PostConstruct// run after bean is constructed // can be multiple
    public void runPostBeanConstructed() {
        System.out.println("Bean created!");
    }

    @PreDestroy// run after bean is destroyed (application is shut down) // can be multiple
    public void runPreBeanDestroyed() {
        System.out.println("Bean destroyed!");
    }

}
