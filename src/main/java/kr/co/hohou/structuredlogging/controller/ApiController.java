package kr.co.hohou.structuredlogging.controller;

import kr.co.hohou.structuredlogging.service.MainService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private static final Logger log = LoggerFactory.getLogger(ApiController.class);
    private final MainService mainService;


    @GetMapping("/process/{userId}")
    public ResponseEntity<String> processRequest(@PathVariable String userId) {
        log.atInfo()
            .setMessage("API request received")
            .addKeyValue("userId", userId)
            .addKeyValue("endpoint", "/api/process")
            .log();

        try {
            String result = mainService.processUserRequest(userId);
            
            log.atInfo()
                .setMessage("API request completed successfully")
                .addKeyValue("userId", userId)
                .addKeyValue("result", result)
                .log();

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.atError()
                .setMessage("API request failed")
                .addKeyValue("userId", userId)
                .addKeyValue("error", e.getMessage())
                .setCause(e)
                .log();

            return ResponseEntity.internalServerError().body("Processing failed");
        }
    }
}