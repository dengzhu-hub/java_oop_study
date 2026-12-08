package com.cockpit.learning;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
public class LocalTimeDisplay implements DashBoardWidget{
    private final LocalTime time;
    private final DateTimeFormatter FORMAT_24H = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final DateTimeFormatter FORMAT_12H = DateTimeFormatter.ofPattern("hh:mm:ss a");


    public LocalTimeDisplay() {
       this(LocalTime.now());
    }

    public  LocalTimeDisplay(int hour, int minute, int second) {
        this(LocalTime.of(hour, minute,second));
    }


    public LocalTimeDisplay(LocalTime now) {
        this.time =  Objects.requireNonNull(now, "LocalTime cannot be null");
        //TODO Auto-generated constructor stub
    }
    public LocalTime getTime() {
        return time;
    }

       public String show24Hour() {
        return time.format(FORMAT_24H);
    }

    public  String show12Hour() {
        return time.format(FORMAT_12H);
    }

    public boolean isNightMode() {
        int hour = time.getHour();
        return  hour > 19 || hour < 6;

    }

    public LocalTimeDisplay addMinute(long minutes) {
        return new LocalTimeDisplay(this.time.plusMinutes(minutes));
    }


    @Override
    public String render() {
        String mode = isNightMode() ? "nightMode" : "dayMode";
        return "LocalTimeDisplay [time= " + show24Hour() + ", mode=" + mode + "]";
    }

    @Override
    public String toString() {
         return "座舱时钟 [" + show24Hour() + "]";

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LocalTimeDisplay that)) return false;
        return Objects.equals(time, that.time);

    }

    @Override
    public int hashCode() {
        return Objects.hash(time);
    }









}
