package de.szut.mylists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class SubjectTest {
    private Subject subject;
    private Observer mockObserver1 = mock(Observer.class);
    private Observer mockObserver2 = mock(Observer.class);

    @BeforeEach
    void setUp(){
        this.subject = spy(Subject.class);
        this.mockObserver1 = mock(Observer.class);
        this.mockObserver2 = mock(Observer.class);
        this.subject.subscribe(mockObserver1);
        this.subject.subscribe(mockObserver2);
    }

    @Test
    void testSubscribeSingleObserver(){
        assertThat(subject.getObserver(0)).isEqualTo(mockObserver1);
        assertThat(subject.getObserver(1)).isEqualTo(mockObserver2);
    }

    @Test
    void testUnsubscribeObserver(){
        assertThat(subject.getObserver(0)).isEqualTo(mockObserver1);
        assertThat(subject.getObserver(1)).isEqualTo(mockObserver2);
        subject.unsubscribe(mockObserver2);
        assertThat(subject.getObserver(0)).isEqualTo(mockObserver1);
        assertThatThrownBy(() -> {
            subject.getObserver(1);
        }).isInstanceOf(IndexOutOfBoundsException.class)
                .hasMessageContaining("Index 1 out of bounds for length 1");
    }

    @Test
    void testNotifyObservers(){
        WeatherData data = new WeatherData(15.5, 80.0, 1017.0);
        subject.notifyObservers(data);
        verify(mockObserver1, times(1)).update(data);
        verify(mockObserver2, times(1)).update(data);
    }
}
