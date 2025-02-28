package de.szut.mylists;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class WeatherDataTest {
    @Test
    void givenWeatherData_whenGetter_ReturnValues(){
        WeatherData data = new WeatherData(15.5, 80.0, 1017.0);
        assertThat(data.getTemperature()).isEqualTo(15.5);
        assertThat(data.getHumidity()).isEqualTo(80.0);
        assertThat(data.getPressure()).isEqualTo(1017.0);
    }

}
