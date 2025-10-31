package com.example.Weather;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private static final String BASE_URL = "https://wttr.in/";

    private final RestTemplate restTemplate;

    public WeatherService() {
        this.restTemplate = new RestTemplate();
    }

    public String getRawWeather(String city) {
        try {
            String url = BASE_URL + city + "?format=j1";
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e) {
            return "{\"error\": \"Failed to fetch weather data: " + e.getMessage() + "\"}";
        }
    }

    public WeatherResponse getWeather(String city) {
        try {
            String url = BASE_URL + city + "?format=j1";
            return restTemplate.getForObject(url, WeatherResponse.class);
        } catch (Exception e) {
            System.err.println("Error fetching weather for " + city + ": " + e.getMessage());
            return null;
        }
    }
}
