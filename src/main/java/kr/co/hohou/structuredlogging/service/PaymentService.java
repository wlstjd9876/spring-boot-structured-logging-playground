package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    public String processPayment(String userId, String amount) {
        log.info("Payment processing started");

        try {
            // Simulate payment processing logic
            Thread.sleep(200); // Simulate external payment gateway call delay

            BigDecimal paymentAmount = new BigDecimal(amount);
            if (paymentAmount.compareTo(BigDecimal.ZERO) <= 0) {
                log.warn("Payment processing failed - invalid amount");

                throw new IllegalArgumentException("Invalid payment amount");
            }

            // Simulate successful payment
            String transactionId = "TXN-" + System.currentTimeMillis();
            String result = String.format("Payment-%s-Success", transactionId);

            log.warn("Payment processing completed successfully");
            return result;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Payment processing interrupted", e);

            throw new RuntimeException("Payment processing interrupted", e);
        } catch (Exception e) {
            log.error("Payment processing failed", e);
            throw e;
        }
    }
}