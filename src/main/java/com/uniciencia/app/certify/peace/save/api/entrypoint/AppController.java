package com.uniciencia.app.certify.peace.save.api.entrypoint;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Configuration
@RestController
@RequestMapping("/app")
@RequiredArgsConstructor
public class AppController {
    @Value("${spring.application.name}")
    private String appName;
    @Value("${spring.application.version}")
    private String appVersion;
    @GetMapping("/version")
    public ResponseEntity<String> getCurrentDate() {
        return ResponseEntity.ok(String.format("nameApp: %s  version: %s  dateNow: %s ", appName, appVersion, LocalDateTime.now().toString()));
    }
}
