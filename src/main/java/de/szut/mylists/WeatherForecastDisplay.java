package de.szut.mylists;

import lombok.Getter;

@Getter
public class WeatherForecastDisplay implements Observer{
    private double lastPressure;
    private double actualPressure;

    @Override
    public void update(WeatherData data) {
        this.lastPressure= this.actualPressure;
        this.actualPressure = data.getPressure();
    }

    public String display() {
        return "Last Pressure: \t"+this.lastPressure+"\nActual Pressure: "+this.actualPressure;
    }
}
