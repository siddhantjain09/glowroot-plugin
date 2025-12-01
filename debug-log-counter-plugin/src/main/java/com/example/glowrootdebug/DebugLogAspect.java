package com.example.glowrootdebug;

import org.glowroot.agent.plugin.api.weaving.Pointcut;
import org.glowroot.agent.plugin.api.weaving.OnBefore;



@Pointcut(
        className = "org.slf4j.Logger",
        methodName = "debug",
        methodParameterTypes = {".."}
)
public class DebugLogAspect {

    @OnBefore
    public static void onBefore() {
        DebugLogCounter.increment();
    }
}
