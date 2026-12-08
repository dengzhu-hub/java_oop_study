package com.cockpit.learning;

public class BatteryDisplay implements DashBoardWidget{
    private final int batteryPercentage;
    public BatteryDisplay(int batteryPercentage) {
        if(batteryPercentage < 0 || batteryPercentage > 100) {
            throw new IllegalArgumentException("Battery percentage must be between 0 and 100");

        }
        this.batteryPercentage = batteryPercentage;

    }

    @Override
    public String render() {
        String mode = batteryPercentage < 20 ? "低电量报警" : "";
        return "BatteryDisplay [batteryPercentage= " + batteryPercentage + "%, mode=" + mode + "]";
    }

}
