package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/test")
    public ResponseEntity<?> testGet(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(Map.of(
                "method", "GET",
                "status", "authenticated",
                "client_id", jwt.getClaim("azp"),
                "subject", jwt.getSubject(),
                "scope", jwt.getClaim("scope")
        ));
    }

    @PostMapping("/test")
    public ResponseEntity<?> testPost(@AuthenticationPrincipal Jwt jwt,
                                      @RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of(
                "method", "POST",
                "status", "authenticated",
                "client_id", jwt.getClaim("azp"),
                "subject", jwt.getSubject(),
                "scope", jwt.getClaim("scope"),
                "body", body != null ? body : "empty"
        ));
    }
}