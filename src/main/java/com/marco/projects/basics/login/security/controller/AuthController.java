package com.marco.projects.basics.login.security.controller;

import com.marco.projects.basics.login.security.service.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final TokenService tokenService;

    public AuthController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @GetMapping("/authorization")
    public ResponseEntity<authorizationResponse> authorizationCheck(@RequestHeader(value = "Authorization") String accessToken) {
        if (tokenService.catchBadAccessToken(accessToken)) {
            return ResponseEntity.ok(new authorizationResponse(accessToken));
        }
        return ResponseEntity.badRequest().build();
    }

    public record authorizationResponse(String accessToken) {
    }

}
