package ro.digitalstack.betfair.strategy;

import ro.digitalstack.betfair.devices.Alarm;
import ro.digitalstack.betfair.devices.Device;
import ro.digitalstack.betfair.devices.Light;
import ro.digitalstack.betfair.devices.Thermostat;

import java.util.List;

public class AwayModeStrategy implements HomeModeStrategy{
    @Override
    public void apply(List<Device> devices) {
        System.out.println("Smart Home Hub is applying AWAY MODE!");
        for(Device d : devices){
            if(d instanceof Alarm){
                d.turnOn();
            }else{
                d.turnOff();
            }
        }
    }
}
