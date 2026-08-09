package com.codebrown.LearnSpringBoot;

import org.springframework.stereotype.Component;

@Component// this is not needed if @Bean is defined for PaymentService (Refer AppConfig Class)
public class PaymentService {

    public void pay() {
        System.out.println("Paying...");
    }
}
