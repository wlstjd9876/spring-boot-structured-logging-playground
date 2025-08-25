package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MainService {
    private final UserService userService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;


    public String processUserRequest(String userId) {
        log.info("Starting main service processing");

        try {
            // 1. User validation (sync)
            String userInfo = userService.validateUser(userId);
            log.debug("User validation completed");

            // 2. Payment processing (sync)
            String paymentResult = paymentService.processPayment(userId, "100.00");
            log.debug("Payment processing completed");

            // 3. Send notification (async)
            notificationService.sendNotificationAsync(userId, "Payment processed successfully");
            log.debug("Notification service called");

            String result = String.format("Processed user %s: %s, %s", userId, userInfo, paymentResult);

            log.info("Main service processing completed");

            return result;
        } catch (Exception e) {
            log.error("Main service processing failed", e);

            throw new RuntimeException("Main service processing failed", e);
        }
    }
}