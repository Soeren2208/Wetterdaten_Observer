package de.szut.mylists;

import lombok.Getter;

@Getter
public class WeatherStation extends Subject{
    private double temperature;
    private double humidity;
    private double pressure;

    public void measurementsChanged(double temperature, double humidity, double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        WeatherData data = new WeatherData(temperature, humidity, pressure);
        notifyObservers(data);
    }
}
