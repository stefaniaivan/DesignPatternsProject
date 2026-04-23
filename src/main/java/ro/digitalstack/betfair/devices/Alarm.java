package ro.digitalstack.betfair.devices;

import ro.digitalstack.betfair.observer.Observer;
import ro.digitalstack.betfair.observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Alarm implements Device, Subject {

    private String name;
    private boolean isOn;
    private List<Observer> observers;

    public Alarm(String name){
        this.name = name;
        isOn = false;
        this.observers = new ArrayList<>();
    }
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " is activated");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(name + " is deactivated");
    }

    public void trigger(){
        System.out.println(name + " is ringing!");
        notifyObservers("ALERT: Alarm triggered - " + name);
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for(Observer observer : observers){
            observer.getNotified(message);
        }
    }
}
