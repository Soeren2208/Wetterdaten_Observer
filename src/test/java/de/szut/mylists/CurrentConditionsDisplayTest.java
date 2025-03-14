package de.szut.mylists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CurrentConditionsDisplayTest {
    private CurrentConditionsDisplay display;

    @BeforeEach
    void setUp(){
        display = new CurrentConditionsDisplay();
        WeatherData data = new WeatherData(15.5, 80.0, 1017.0);
        display.update(data);
    }

    @Test
    void testUpdate(){
        assertThat(display.getTemperature()).isEqualTo(15.5);
        assertThat(display.getHumidity()).isEqualTo(80.0);
    }

    @Test
    void testDisplay(){
        String dataDisplayed = "Temperature:\t"+15.5+"\nHumidity:\t"+80.0;
        assertThat(display.display()).isEqualTo(dataDisplayed);
    }
}
