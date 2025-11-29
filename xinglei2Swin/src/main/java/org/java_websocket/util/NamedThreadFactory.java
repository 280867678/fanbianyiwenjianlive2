package org.java_websocket.util;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.cli.HelpFormatter;

public class NamedThreadFactory implements ThreadFactory {
    private final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
    private final AtomicInteger threadNumber = new AtomicInteger(1);
    private final String threadPrefix;

    public NamedThreadFactory(String str) {
        this.threadPrefix = str;
    }

    public Thread newThread(Runnable runnable) {
        runnable = this.defaultThreadFactory.newThread(runnable);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.threadPrefix);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(this.threadNumber);
        runnable.setName(stringBuilder.toString());
        return runnable;
    }
}
