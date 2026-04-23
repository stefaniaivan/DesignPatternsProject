package ro.digitalstack.betfair.devices;

public class Thermostat implements Device{
    private String name;
    private double temperature;
    private boolean isOn;

    public Thermostat(String name){
        this.name = name;
        this.temperature = 20.0;
        this.isOn = false;
    }


    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " is ON");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(name + " is OFF");
    }

    public void setTemperature(double temperature){
        this.temperature = temperature;
        System.out.println(name + ":temperature set to " + temperature + " degrees");
    }
}
