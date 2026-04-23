package ro.digitalstack.betfair.strategy;

import ro.digitalstack.betfair.devices.Device;

import java.util.List;

public interface HomeModeStrategy {
    void apply(List<Device> devices);
}
