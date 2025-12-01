package com.example.glowrootdebug;

import java.util.concurrent.ConcurrentLinkedQueue;

public class DebugLogCounter {

    private static final ConcurrentLinkedQueue<Long> timestamps = new ConcurrentLinkedQueue<>();
    private static final long WINDOW_MS = 5 * 60 * 1000; // 5 minutes

    public static void increment() {
        long now = System.currentTimeMillis();
        timestamps.add(now);
        cleanup(now);
    }

    private static void cleanup(long now) {
        while (!timestamps.isEmpty() && now - timestamps.peek() > WINDOW_MS) {
            timestamps.poll();
        }
    }

    public static int getCount() {
        cleanup(System.currentTimeMillis());
        return timestamps.size();
    }
}
