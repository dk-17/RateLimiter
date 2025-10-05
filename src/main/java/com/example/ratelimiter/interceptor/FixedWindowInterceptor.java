package com.example.ratelimiter.interceptor;

import com.example.ratelimiter.utils.KeyResolver;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class FixedWindowInterceptor implements HandlerInterceptor {

    // class inside class ? i don't know wy class creatd instead of method.
    private static class Window {
        long start;
        AtomicInteger count = new AtomicInteger(0);
        Window(long start) { this.start = start; }
    }

    private final ConcurrentHashMap<String, Window> windows = new ConcurrentHashMap<>();
    private final int limit = 5;
    private final long windowMillis = 10000; // 10 seconds

    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String key = KeyResolver.resolve(req);
        long now = System.currentTimeMillis();
        Window w = windows.computeIfAbsent(key, k -> new Window(now));

        synchronized (w) {
            if (now - w.start >= windowMillis) {
                w.start = now;
                w.count.set(0);
            }
            if (w.count.incrementAndGet() > limit) {
                res.setStatus(429);
                res.getWriter().write("Too Many Requests - Fixed Window");
                return false;
            }
        }
        return true;
    }
}
