package com.example.spring_ai_function;

import org.apache.coyote.Request;
import org.apache.coyote.Response;

import java.util.function.Function;

public class WeatherService implements Function<WeatherService.WeatherRequest, WeatherService.WeatherResponse> {

    public enum Unit {C, F}

    public record WeatherRequest(String location, Unit unit) {
    }

    public record WeatherResponse(double temp, Unit unit) {
    }
    public WeatherResponse apply(WeatherRequest request) {
        return new WeatherResponse(30.0, Unit.C);
    }


}

//register this function with spring and with openai
