package org.fourthline.cling;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultUpnpServiceConfiguration$ClingThreadFactory implements ThreadFactory {
    protected final ThreadGroup group;
    protected final String namePrefix = "cling-";
    protected final AtomicInteger threadNumber = new AtomicInteger(1);

    public DefaultUpnpServiceConfiguration$ClingThreadFactory() {
        SecurityManager securityManager = System.getSecurityManager();
        this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
    }

    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.group;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("cling-");
        stringBuilder.append(this.threadNumber.getAndIncrement());
        Thread thread = new Thread(threadGroup, runnable, stringBuilder.toString(), 0);
        if (thread.isDaemon() != null) {
            thread.setDaemon(null);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}
