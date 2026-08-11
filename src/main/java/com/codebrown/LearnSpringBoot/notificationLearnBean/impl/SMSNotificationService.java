package com.codebrown.LearnSpringBoot.notificationLearnBean.impl;

import com.codebrown.LearnSpringBoot.notificationLearnBean.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier(value = "smsNotification")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
public class SMSNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS... " + message);
    }
}
