package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    public String validateUser(String userId) {
        log.info("User validation started");

        try {
            // Simulate validation logic
            Thread.sleep(100); // Simulate DB call delay

            if (userId == null || userId.trim().isEmpty()) {
                log.warn("User validation failed - invalid userId");
                throw new IllegalArgumentException("Invalid user ID");
            }

            String userInfo = String.format("User-%s-Validated", userId);

            log.info("User validation completed successfully");
            return userInfo;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("User validation interrupted", e);

            throw new RuntimeException("User validation interrupted", e);
        } catch (Exception e) {
            log.error("User validation failed", e);

            throw e;
        }
    }
}