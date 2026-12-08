package com.cockpit.learning;

public class SpeedDisplay implements DashBoardWidget{
    private final int speedKmh;
    public SpeedDisplay(int speedKmh) {
         if (speedKmh < 0) {
            throw new IllegalArgumentException("Speed not less than 0");

         }
         this.speedKmh = speedKmh;

    }

    @Override
    public String render() {
        return "SpeedDisplay [speedKmh= " + speedKmh + "]";
    }




}
