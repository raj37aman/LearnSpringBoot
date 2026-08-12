package com.codebrown.LearnSpringBoot;

import com.codebrown.LearnSpringBoot.notificationLearnBean.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class LearnSpringBootApplication implements CommandLineRunner {

    @Autowired
    PaymentService paymentService;

//    @Autowired(required = false)
//    NotificationService notificationService;// Fields Dependency Injection // but this is not recommended

//    final NotificationService notificationService;// Constructor Dependency Injection// @Autowired not needed // preferred - it can be made final (immutable)
//    public LearnSpringBootApplication(NotificationService notificationService) {
//        this.notificationService = notificationService;
//    }

    // if you want both beans
    @Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {
        SpringApplication.run(LearnSpringBootApplication.class, args);
        System.out.println("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
        System.out.println("* * * * * * * * * * * * * * * * * * * * * * * * * Project Started Successfully! * * * * * * * * * * * * * * * * * * * * * * * * *");
        System.out.println("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
	}

    @Override
    public void run(String... args) throws Exception {
        paymentService.pay();
//        notificationService.send("Payment Done");

        // To use multiple bean
        for (var notificationService: notificationServiceMap.entrySet()) {
            System.out.println("key: " + notificationService.getKey());
            notificationService.getValue().send("Payment Done!");
        }
    }
}
