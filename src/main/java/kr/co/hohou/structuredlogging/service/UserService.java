package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public String validateUser(String userId) {
        log.atInfo()
            .setMessage("User validation started")
            .addKeyValue("userId", userId)
            .addKeyValue("service", "UserService")
            .log();

        try {
            // Simulate validation logic
            Thread.sleep(100); // Simulate DB call delay
            
            if (userId == null || userId.trim().isEmpty()) {
                log.atWarn()
                    .setMessage("User validation failed - invalid userId")
                    .addKeyValue("userId", userId)
                    .addKeyValue("reason", "empty_or_null")
                    .log();
                
                throw new IllegalArgumentException("Invalid user ID");
            }

            String userInfo = String.format("User-%s-Validated", userId);
            
            log.atInfo()
                .setMessage("User validation completed successfully")
                .addKeyValue("userId", userId)
                .addKeyValue("userInfo", userInfo)
                .addKeyValue("validationStatus", "success")
                .log();

            return userInfo;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.atError()
                .setMessage("User validation interrupted")
                .addKeyValue("userId", userId)
                .setCause(e)
                .log();
            
            throw new RuntimeException("User validation interrupted", e);
        } catch (Exception e) {
            log.atError()
                .setMessage("User validation failed")
                .addKeyValue("userId", userId)
                .addKeyValue("error", e.getMessage())
                .setCause(e)
                .log();
            
            throw e;
        }
    }
}