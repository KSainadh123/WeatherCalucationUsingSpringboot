package com.example.Weather;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public String getWeather(@RequestParam String city) {
        return weatherService.getRawWeather(city);
    }

    @GetMapping("/simple")
    public String getSimpleWeather(@RequestParam String city) {
        WeatherResponse response = weatherService.getWeather(city);

        if (response == null || response.getCurrentCondition() == null || response.getCurrentCondition().isEmpty()) {
            return "Unable to fetch weather for '" + city + "'. Please check the city name.";
        }

        WeatherResponse.CurrentCondition condition = response.getCurrentCondition().get(0);

        if (condition.getWeatherDesc() == null || condition.getWeatherDesc().isEmpty()) {
            return "Weather data is incomplete for '" + city + "'.";
        }

        return "Weather in " + city + ": " +
                condition.getWeatherDesc().get(0).getValue() +
                ", Temp: " + condition.getTempC() + "°C, " +
                "Humidity: " + condition.getHumidity() + "%";
    }
}
