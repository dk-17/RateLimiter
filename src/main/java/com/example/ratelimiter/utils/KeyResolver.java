package com.example.ratelimiter.utils;

import jakarta.servlet.http.HttpServletRequest;

public class KeyResolver {
    public static String resolve(HttpServletRequest request) {
        String apiKey = request.getHeader("X-API-Key");
        return (apiKey == null || apiKey.isEmpty()) ? request.getRemoteAddr() : apiKey;
    }
}
