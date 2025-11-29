package com.alibaba.android.arouter.thread;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.launcher.ARouter;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultThreadFactory implements ThreadFactory {
    private static final AtomicInteger poolNumber = new AtomicInteger(1);
    private final ThreadGroup group;
    private final String namePrefix;
    private final AtomicInteger threadNumber = new AtomicInteger(1);

    public DefaultThreadFactory() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.group = threadGroup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ARouter task pool No.");
        stringBuilder.append(poolNumber.getAndIncrement());
        stringBuilder.append(", thread No.");
        this.namePrefix = stringBuilder.toString();
    }

    public Thread newThread(@NonNull Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.namePrefix);
        stringBuilder.append(this.threadNumber.getAndIncrement());
        String stringBuilder2 = stringBuilder.toString();
        ILogger iLogger = ARouter.logger;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Thread production, name is [");
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("]");
        iLogger.info("ARouter::", stringBuilder3.toString());
        Thread thread = new Thread(this.group, runnable, stringBuilder2, 0);
        if (thread.isDaemon() != null) {
            thread.setDaemon(null);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new UncaughtExceptionHandler() {
            public void uncaughtException(Thread thread, Throwable th) {
                ILogger iLogger = ARouter.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Running task appeared exception! Thread [");
                stringBuilder.append(thread.getName());
                stringBuilder.append("], because [");
                stringBuilder.append(th.getMessage());
                stringBuilder.append("]");
                iLogger.info("ARouter::", stringBuilder.toString());
            }
        });
        return thread;
    }
}
