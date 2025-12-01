package com.example.glowrootdebug;

public class DebugLogMetric {

    // Glowroot will instrument this method as a gauge
    public static int getDebugLogCount() {
        return DebugLogCounter.getCount();
    }
}
