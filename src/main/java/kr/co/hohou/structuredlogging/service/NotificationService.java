package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    @Async
    public CompletableFuture<Void> sendNotificationAsync(String userId, String message) {
        log.info("Async notification processing started");

        try {
            // Simulate notification sending logic
            Thread.sleep(500); // Simulate external notification service call delay

            if (message == null || message.trim().isEmpty()) {
                log.warn("Notification sending failed - invalid message");

                throw new IllegalArgumentException("Invalid notification message");
            }

            // Simulate successful notification
            String notificationId = "NOTIF-" + System.currentTimeMillis();

            log.info("Async notification sent successfully. notificationId : " + notificationId);

            return CompletableFuture.completedFuture(null);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Async notification processing interrupted");

            throw new RuntimeException("Notification processing interrupted", e);
        } catch (Exception e) {
            log.error("Async notification processing failed");
            throw e;
        }
    }

}