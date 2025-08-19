package com.example.demo.Security;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class CorsSecurity implements WebMvcConfigurer{

    @Override
    public void addCorsMappings(CorsRegistry registry){
         registry.addMapping("/**")
            .allowedMethods("POST", "GET", "PUT", "DELETE")
            .allowedOrigins("http://127.0.0.1:5500")
            .allowCredentials(true);
    }
}
