package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MainService {

    private static final Logger log = LoggerFactory.getLogger(MainService.class);
    
    private final UserService userService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;


    public String processUserRequest(String userId) {
        log.atInfo()
            .setMessage("Starting main service processing")
            .addKeyValue("userId", userId)
            .addKeyValue("service", "MainService")
            .log();

        try {
            // 1. User validation (sync)
            String userInfo = userService.validateUser(userId);
            log.atDebug()
                .setMessage("User validation completed")
                .addKeyValue("userId", userId)
                .addKeyValue("userInfo", userInfo)
                .log();

            // 2. Payment processing (sync)
            String paymentResult = paymentService.processPayment(userId, "100.00");
            log.atDebug()
                .setMessage("Payment processing completed")
                .addKeyValue("userId", userId)
                .addKeyValue("paymentResult", paymentResult)
                .log();

            // 3. Send notification (async)
            notificationService.sendNotificationAsync(userId, "Payment processed successfully");
            log.atDebug()
                .setMessage("Notification service called")
                .addKeyValue("userId", userId)
                .addKeyValue("notificationType", "payment_success")
                .log();

            String result = String.format("Processed user %s: %s, %s", userId, userInfo, paymentResult);
            
            log.atInfo()
                .setMessage("Main service processing completed")
                .addKeyValue("userId", userId)
                .addKeyValue("result", result)
                .log();

            return result;
        } catch (Exception e) {
            log.atError()
                .setMessage("Main service processing failed")
                .addKeyValue("userId", userId)
                .addKeyValue("error", e.getMessage())
                .setCause(e)
                .log();
            
            throw new RuntimeException("Main service processing failed", e);
        }
    }
}