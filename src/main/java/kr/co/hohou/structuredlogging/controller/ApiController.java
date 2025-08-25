package kr.co.hohou.structuredlogging.controller;

import kr.co.hohou.structuredlogging.service.MainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ApiController {
    private final MainService mainService;


    @GetMapping("/process/{userId}")
    public ResponseEntity<String> processRequest(@PathVariable String userId) {
        log.info("API request received");

        try {
            String result = mainService.processUserRequest(userId);


            log.info("API request completed successfully");

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("API request failed", e);

            return ResponseEntity.internalServerError().body("Processing failed");
        }
    }
}