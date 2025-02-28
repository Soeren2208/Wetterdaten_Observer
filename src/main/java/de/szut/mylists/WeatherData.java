package de.szut.mylists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WeatherData {
    private double temperature;
    private double humidity;
    private double pressure;
}
