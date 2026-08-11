package com.codebrown.LearnSpringBoot.notificationLearnBean.impl;

import com.codebrown.LearnSpringBoot.notificationLearnBean.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Primary

@Component
@Qualifier(value = "emailNotification")
//@ConditionalOnProperty(name = "notification.type", havingValue = "email")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending Email... " + message);
    }
}
