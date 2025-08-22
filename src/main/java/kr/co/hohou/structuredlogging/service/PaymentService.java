package kr.co.hohou.structuredlogging.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public String processPayment(String userId, String amount) {
        log.atInfo()
            .setMessage("Payment processing started")
            .addKeyValue("userId", userId)
            .addKeyValue("amount", amount)
            .addKeyValue("service", "PaymentService")
            .log();

        try {
            // Simulate payment processing logic
            Thread.sleep(200); // Simulate external payment gateway call delay
            
            BigDecimal paymentAmount = new BigDecimal(amount);
            if (paymentAmount.compareTo(BigDecimal.ZERO) <= 0) {
                log.atWarn()
                    .setMessage("Payment processing failed - invalid amount")
                    .addKeyValue("userId", userId)
                    .addKeyValue("amount", amount)
                    .addKeyValue("reason", "invalid_amount")
                    .log();
                
                throw new IllegalArgumentException("Invalid payment amount");
            }

            // Simulate successful payment
            String transactionId = "TXN-" + System.currentTimeMillis();
            String result = String.format("Payment-%s-Success", transactionId);
            
            log.atInfo()
                .setMessage("Payment processing completed successfully")
                .addKeyValue("userId", userId)
                .addKeyValue("amount", amount)
                .addKeyValue("transactionId", transactionId)
                .addKeyValue("paymentStatus", "success")
                .log();

            return result;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.atError()
                .setMessage("Payment processing interrupted")
                .addKeyValue("userId", userId)
                .addKeyValue("amount", amount)
                .setCause(e)
                .log();
            
            throw new RuntimeException("Payment processing interrupted", e);
        } catch (Exception e) {
            log.atError()
                .setMessage("Payment processing failed")
                .addKeyValue("userId", userId)
                .addKeyValue("amount", amount)
                .addKeyValue("error", e.getMessage())
                .setCause(e)
                .log();
            
            throw e;
        }
    }
}