package org.example;

import org.example.config.WebPreHandleInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 为请求添加自定义的拦截器
@Configuration
public class AuthInterceptorConfig implements WebMvcConfigurer {

    private final WebPreHandleInterceptor jwtInterceptor;

    public AuthInterceptorConfig(WebPreHandleInterceptor jwtInterceptor) {
        this.jwtInterceptor = jwtInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.jwtInterceptor).addPathPatterns("/**");
    }
}
