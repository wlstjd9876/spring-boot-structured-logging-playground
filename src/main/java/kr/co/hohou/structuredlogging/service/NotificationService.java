package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    @Async
    public CompletableFuture<Void> sendNotificationAsync(String userId, String message) {
        log.atInfo()
            .setMessage("Async notification processing started")
            .addKeyValue("userId", userId)
            .addKeyValue("message", message)
            .addKeyValue("service", "NotificationService")
            .addKeyValue("thread", Thread.currentThread().getName())
            .log();

        try {
            // Simulate notification sending logic
            Thread.sleep(500); // Simulate external notification service call delay
            
            if (message == null || message.trim().isEmpty()) {
                log.atWarn()
                    .setMessage("Notification sending failed - invalid message")
                    .addKeyValue("userId", userId)
                    .addKeyValue("message", message)
                    .addKeyValue("reason", "empty_message")
                    .addKeyValue("thread", Thread.currentThread().getName())
                    .log();
                
                throw new IllegalArgumentException("Invalid notification message");
            }

            // Simulate successful notification
            String notificationId = "NOTIF-" + System.currentTimeMillis();
            
            log.atInfo()
                .setMessage("Async notification sent successfully")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("notificationId", notificationId)
                .addKeyValue("notificationStatus", "sent")
                .addKeyValue("thread", Thread.currentThread().getName())
                .log();

            return CompletableFuture.completedFuture(null);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.atError()
                .setMessage("Async notification processing interrupted")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("thread", Thread.currentThread().getName())
                .setCause(e)
                .log();
            
            throw new RuntimeException("Notification processing interrupted", e);
        } catch (Exception e) {
            log.atError()
                .setMessage("Async notification processing failed")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("error", e.getMessage())
                .addKeyValue("thread", Thread.currentThread().getName())
                .setCause(e)
                .log();
            
            throw e;
        }
    }

    public void sendNotificationSync(String userId, String message) {
        log.atInfo()
            .setMessage("Sync notification processing started")
            .addKeyValue("userId", userId)
            .addKeyValue("message", message)
            .addKeyValue("service", "NotificationService")
            .addKeyValue("thread", Thread.currentThread().getName())
            .log();

        try {
            Thread.sleep(300);
            
            String notificationId = "SYNC-NOTIF-" + System.currentTimeMillis();
            
            log.atInfo()
                .setMessage("Sync notification sent successfully")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("notificationId", notificationId)
                .addKeyValue("notificationStatus", "sent")
                .addKeyValue("thread", Thread.currentThread().getName())
                .log();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.atError()
                .setMessage("Sync notification processing interrupted")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("thread", Thread.currentThread().getName())
                .setCause(e)
                .log();
            
            throw new RuntimeException("Notification processing interrupted", e);
        } catch (Exception e) {
            log.atError()
                .setMessage("Sync notification processing failed")
                .addKeyValue("userId", userId)
                .addKeyValue("message", message)
                .addKeyValue("error", e.getMessage())
                .addKeyValue("thread", Thread.currentThread().getName())
                .setCause(e)
                .log();
            
            throw e;
        }
    }
}