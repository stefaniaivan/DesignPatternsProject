package ro.digitalstack.betfair.strategy;

import ro.digitalstack.betfair.devices.Device;
import ro.digitalstack.betfair.devices.Light;
import ro.digitalstack.betfair.devices.Thermostat;

import java.util.List;

public class ComfortModeStrategy implements HomeModeStrategy {
    @Override
    public void apply(List<Device> devices) {
        System.out.println("Smart Home Hub is applying COMFORT MODE!");
        for(Device d : devices){
            if(d instanceof Light light){
                light.setIntensity(100);
                light.turnOn();
            }else if(d instanceof Thermostat thermostat){
                thermostat.setTemperature(23);
                thermostat.turnOn();
            }else{
                d.turnOff();
            }
        }
    }
}
