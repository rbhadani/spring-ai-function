package com.example.spring_ai_function;

import org.springframework.context.annotation.Configuration;

@Configuration("x-rapidapi")
public record WeatherConfigProperties(String key,String host,String url) {
}
