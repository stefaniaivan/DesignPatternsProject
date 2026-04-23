package ro.digitalstack.betfair;

import ro.digitalstack.betfair.devices.Alarm;
import ro.digitalstack.betfair.devices.Light;
import ro.digitalstack.betfair.devices.Thermostat;
import ro.digitalstack.betfair.observer.User;
import ro.digitalstack.betfair.strategy.AwayModeStrategy;
import ro.digitalstack.betfair.strategy.ComfortModeStrategy;
import ro.digitalstack.betfair.strategy.EcoModeStrategy;

public class Main {
    public static void main(String[] args) {
        //Singleton
        SmartHomeHub hub = SmartHomeHub.getInstance();

        hub.addDevice(new Light("Living Room lamp"));
        hub.addDevice(new Light("Bedroom 1 lamp"));
        hub.addDevice(new Light("Bedroom 2 lamp"));
        hub.addDevice(new Light("Kitchen lamp"));

        hub.addDevice(new Thermostat("Main thermostat"));

        Alarm bedroom1 = new Alarm("Bedroom 1 window alarm");
        hub.addDevice(bedroom1);
        Alarm bedroom2 = new Alarm("Bedroom 2 window alarm");
        hub.addDevice(bedroom2);
        Alarm mainDoor = new Alarm("Main door alarm");
        hub.addDevice(mainDoor);
        hub.addDevice(new Alarm("Secondary door alarm"));
        hub.addDevice(new Alarm("Living room window alarm"));
        hub.addDevice(new Alarm("Bathroom window alarm"));
        hub.addDevice(new Alarm("Hall window alarm"));

        hub.setCurrentMode(new ComfortModeStrategy());
        System.out.println();
        hub.setCurrentMode(new EcoModeStrategy());
        System.out.println();
        hub.setCurrentMode(new AwayModeStrategy());
        System.out.println();

        User stefania = new User("Stefania");
        User maria = new User("Maria");

        //Stefania are dormitorul 1
        bedroom1.addObserver(stefania);

        //Maria are dormitorul 2
        bedroom2.addObserver(maria);

        mainDoor.addObserver(maria);
        mainDoor.addObserver(stefania);

        bedroom1.trigger();
        bedroom2.trigger();
        mainDoor.trigger();

    }
}