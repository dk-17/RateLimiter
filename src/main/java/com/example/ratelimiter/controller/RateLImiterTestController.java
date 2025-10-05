package com.example.ratelimiter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class RateLImiterTestController {

    @GetMapping("/fixed/test")
    public String fixedTest() {
        return "Fixed Window: Request OK";
    }

    @GetMapping("/guava/test")
    public String guavaTest() {
        return "Guava Token Bucket: Request OK";
    }

    @GetMapping("/bucket4j/test")
    public String bucket4jTest() {
        return "Bucket4j: Request OK";
    }

    @GetMapping("/redis-fixed/test")
    public String redisFixedTest() {
        return "Redis Fixed Window: Request OK";
    }

    @GetMapping("/redis-slide/test")
    public String redisSlideTest() {
        return "Redis Sliding Window: Request OK";
    }
}
