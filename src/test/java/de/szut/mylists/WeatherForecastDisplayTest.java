package de.szut.mylists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class WeatherForecastDisplayTest {
    private WeatherForecastDisplay display;

    @BeforeEach
    void setUp(){
        display = new WeatherForecastDisplay();
        WeatherData data = new WeatherData(15.5, 80.0, 1017.0);
        display.update(data);
        WeatherData nextData = new WeatherData(15.5, 80.0, 1050.0);
        display.update(nextData);
    }

    @Test
    void testUpdate(){
        assertThat(display.getLastPressure()).isEqualTo(1017.0);
        assertThat(display.getActualPressure()).isEqualTo(1050.0);
    }

    @Test
    void testDisplay(){
        String dataDisplayed = "Last Pressure: \t"+1017.0+"\nActual Pressure: "+1050.0;
        assertThat(display.display()).isEqualTo(dataDisplayed);
    }
}
