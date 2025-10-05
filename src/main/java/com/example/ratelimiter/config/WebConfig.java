package com.example.ratelimiter.config;

import com.example.ratelimiter.interceptor.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
    @Autowired FixedWindowInterceptor fixedWindowInterceptor;
    // Similarly, autowire other interceptors

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(fixedWindowInterceptor).addPathPatterns("/fixed/**");
        // Add other interceptors for their endpoints
    }
}
