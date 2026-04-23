package ro.digitalstack.betfair.devices;

public class Light implements Device{

    private String name;
    private int intensity;
    private boolean isOn;
    public Light(String name){
        this.name = name;
        this.intensity = 0;
        isOn = false;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " is ON. Intensity set to " + intensity);
    }

    @Override
    public void turnOff() {
        isOn = false;
        intensity = 0;
        System.out.println(name + " is OFF");
    }

    public void setIntensity(int intensity){
        this.intensity = intensity;
    }
}
