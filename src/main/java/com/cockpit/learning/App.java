package com.cockpit.learning;

import java.time.DateTimeException;
import java.util.ArrayList;

public class App {


    public static void main(String[] args) {




         ArrayList<DashBoardWidget> widgets = new ArrayList<>();
         widgets.add(new LocalTimeDisplay());
         widgets.add(new BatteryDisplay(15));
         widgets.add(new SpeedDisplay(120));
        System.out.println("=== 座舱仪表盘开始刷新 ===");
        for (DashBoardWidget widget : widgets) {
            System.out.println(widget.render());
        }
          System.out.println("==========================");







        int age = 12;

        LocalTimeDisplay nowClock = new LocalTimeDisplay();
        System.out.println(nowClock);
        System.out.println("12小时制时间:" + nowClock.show12Hour());


        // Create a LocalTimeDisplay object for 23:30:00
        try {
              LocalTimeDisplay nightClock = new LocalTimeDisplay(25, 30, 15);
        System.out.println("测试23:30:00是夜间模式吗？" + nightClock.isNightMode());

        }catch(DateTimeException e) {
            System.out.println("时间创建失败，原因是:" + e.getMessage());

        }



        //创建一个新对象，源对象不改变。
          LocalTimeDisplay nightClock = new LocalTimeDisplay(23, 30, 15);
        LocalTimeDisplay lateClock = nightClock.addMinute(56);
        System.out.println("原时间是:" + nightClock.show24Hour());
        System.out.println("新创建时间:" + lateClock.show24Hour());


         // 4. 体会 == 和 equals 的区别（还记得栈和堆吗？）
         LocalTimeDisplay sameTimeClock = new LocalTimeDisplay(23,30,15);
         LocalTimeDisplay sameTimeClock2 = sameTimeClock;
         System.out.println("sameTimeClock == lateClock ? " + (sameTimeClock == sameTimeClock2));
         System.out.println("sameTimeClock.equals(nightClock ? " + sameTimeClock.equals(nightClock));


        System.out.println("=== Cockpit Java Lab ===");
        System.out.println("Java learning workspace is running.");

        CollectionDemo.run();
        System.out.println(age);
    }
}
