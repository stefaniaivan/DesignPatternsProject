package ro.digitalstack.betfair;

import ro.digitalstack.betfair.devices.Device;
import ro.digitalstack.betfair.strategy.HomeModeStrategy;

import java.util.ArrayList;
import java.util.List;

public class SmartHomeHub {
    private static SmartHomeHub smartHomeHubInstance;
    private List<Device> devices;
    private HomeModeStrategy currentMode;

    private SmartHomeHub(){
        this.devices = new ArrayList<>();
    }

    public static SmartHomeHub getInstance(){
        if(SmartHomeHub.smartHomeHubInstance != null){
            return smartHomeHubInstance;
        }else{
            SmartHomeHub.smartHomeHubInstance = new SmartHomeHub();
            return smartHomeHubInstance;
        }
    }

    public void addDevice(Device device){
        devices.add(device);
    }

    public void setCurrentMode(HomeModeStrategy currentMode){
        this.currentMode = currentMode;
        currentMode.apply(devices);

    }

}
