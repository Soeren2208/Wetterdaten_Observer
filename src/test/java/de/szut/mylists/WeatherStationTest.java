package de.szut.mylists;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import org.mockito.ArgumentCaptor;

public class WeatherStationTest {
    @Test
    void testMeasurementsChanged(){
        WeatherStation station = spy(new WeatherStation());
        station.measurementsChanged(15.5, 80.0, 1017.0);

        assertThat(station.getTemperature()).isEqualTo(15.5);
        assertThat(station.getHumidity()).isEqualTo(80.0);
        assertThat(station.getPressure()).isEqualTo(1017.0);

        // Erzeuge einen ArgumentCaptor für WeatherData
        ArgumentCaptor<WeatherData> captor = ArgumentCaptor.forClass(WeatherData.class);
        // Verifiziere, dass notifyObservers() aufgerufen wurde und fange das Argument ab
        verify(station).notifyObservers(captor.capture());
        WeatherData capturedData = captor.getValue();

        // Überprüfe, ob das abgefangene WeatherData-Objekt die erwarteten Werte enthält
        assertThat(capturedData.getTemperature()).isEqualTo(15.5);
        assertThat(capturedData.getHumidity()).isEqualTo(80.0);
        assertThat(capturedData.getPressure()).isEqualTo(1017.0);
    }
}
