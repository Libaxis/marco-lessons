package com.marco.projects.basics.login.security.service;

import org.springframework.stereotype.Service;

@Service
public class TokenService {

    public boolean catchBadAccessToken(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            return false;
        } else if (accessToken.length() < 7) {
            return false;
        } else if (!accessToken.startsWith("Bearer ")) {
            return false;
        } else return accessToken.substring(7).equals("testToken");
    }

}
