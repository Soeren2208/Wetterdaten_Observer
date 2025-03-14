package de.szut.mylists;

import lombok.Getter;

@Getter
public class CurrentConditionsDisplay implements Observer {
    private double temperature;
    private double humidity;

    @Override
    public void update(WeatherData data) {
        this.temperature = data.getTemperature();
        this.humidity = data.getHumidity();
    }

    public String display() {
        return "Temperature:\t"+this.temperature+"\nHumidity:\t"+this.humidity;
    }
}
