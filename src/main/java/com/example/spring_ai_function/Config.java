package com.example.spring_ai_function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

@Configuration
public class Config {
@Bean
@Description("get the weather of the location")
    public Function<WeatherService.WeatherRequest,WeatherService.WeatherResponse> getWeather(){
        return new WeatherService();
    }
}
