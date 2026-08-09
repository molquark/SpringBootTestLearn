package com.molquark.springboottestlearn.interceptor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@Component
public class GlobalLogInterceptor implements HandlerInterceptor {

    public static final String START_TIME_ATTRIBUTE = "globalLogInterceptor.startTime";

    @Override
    public boolean preHandle(HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        request.setAttribute(START_TIME_ATTRIBUTE, System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                @NonNull HttpServletResponse response,
                                @NonNull Object handler, Exception ex) {
        long startTime = (long) request.getAttribute(START_TIME_ATTRIBUTE);
        long costMs = System.currentTimeMillis() - startTime;
        String path = request.getRequestURI();
        if (ex == null) {
            log.info("request completed: [{}] {} -> status {} ({} ms)",
                    request.getMethod(), path, response.getStatus(), costMs);
        } else {
            log.error("request failed: [{}] {} ({} ms)", request.getMethod(), path, costMs, ex);
        }
    }
}
