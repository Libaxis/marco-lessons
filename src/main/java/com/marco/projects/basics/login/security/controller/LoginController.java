package com.marco.projects.basics.login.security.controller;

import com.marco.projects.basics.login.security.User.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LoginController {

    @GetMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        if (!request.username.equals(User.username) | !request.password.equals(User.password)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(new LoginResponse("testToken"));
    }

    public record LoginRequest(String username, String password) {
    }

    public record LoginResponse(String accessToken) {
    }

}
