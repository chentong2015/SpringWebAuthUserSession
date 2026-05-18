package org.example.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.service.InMemoryCacheService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

// TODO. 拦截并验证携带Token的请求是否正确
@Component
public class WebPreHandleInterceptor implements HandlerInterceptor {

    private final InMemoryCacheService cacheService;

    public WebPreHandleInterceptor(InMemoryCacheService cacheService) {
        this.cacheService = cacheService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String tokenRequest = header.substring(7);

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            Jwt jwt = (Jwt) authentication.getPrincipal();

            String token = jwt.getTokenValue();
            if (!tokenRequest.equals(token)) {
                throw new BadCredentialsException("Request Token is not the same");
            }

            // 验证请求的Username和Token是否在缓存中生成过
            String username = jwt.getClaim("username").toString();
            if (!this.cacheService.existToken(username, token)) {
                throw new BadCredentialsException("Invalid token");
            }
        }

        // For requests without token
        return true;
    }
}
