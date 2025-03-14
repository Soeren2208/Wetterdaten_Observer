package de.szut.mylists;

import lombok.Getter;

@Getter
public class WeatherStatisticsDisplay implements Observer{
    private double temperature;
    private double humidity;
    private double pressure;

    @Override
    public void update(WeatherData data) {
        this.temperature = data.getTemperature();
        this.humidity = data.getHumidity();
        this.pressure = data.getPressure();
    }

    public String display() {
        return "Temperature:\t"+this.temperature+"\nHumidity:\t"+this.humidity+"\nPressure: "+this.pressure;
    }
}
