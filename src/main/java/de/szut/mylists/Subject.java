package de.szut.mylists;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    private List<Observer> observerList = new ArrayList<>();

    public void subscribe(Observer observer) {
        this.observerList.add(observer);
    }

    public Observer getObserver(int index) {
        return this.observerList.get(index);
    }

    public void unsubscribe(Observer observer) {
        this.observerList.remove(observer);
    }

    public void notifyObservers(WeatherData data){
        for (Observer observer: this.observerList) {
            observer.update(data);
        }
    }
}
