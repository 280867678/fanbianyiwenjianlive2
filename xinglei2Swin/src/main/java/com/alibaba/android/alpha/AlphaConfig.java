package com.alibaba.android.alpha;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class AlphaConfig {
    private static Context sContext = null;
    private static int sCoreThreadNum = Runtime.getRuntime().availableProcessors();
    private static ExecutorService sExecutor = null;
    private static boolean sIsLoggable = true;
    private static boolean sShowToastToAlarm = false;
    private static ThreadFactory sThreadFactory;
    private static int sWarningTime = 400;

    public static void setCoreThreadNum(int i) {
        sCoreThreadNum = i;
    }

    public static void setThreadFactory(ThreadFactory threadFactory) {
        sThreadFactory = threadFactory;
    }

    public static void setExecutorService(ExecutorService executorService) {
        sExecutor = executorService;
    }

    public static void setLoggable(boolean z) {
        sIsLoggable = z;
    }

    public static void setWarningTime(int i) {
        sWarningTime = i;
    }

    public static void setShowToastToAlarm(Context context, boolean z) {
        sContext = context;
        sShowToastToAlarm = z;
    }

    static boolean isLoggable() {
        return sIsLoggable;
    }

    static ThreadFactory getThreadFactory() {
        if (sThreadFactory == null) {
            sThreadFactory = getDefaultThreadFactory();
        }
        return sThreadFactory;
    }

    static ExecutorService getExecutor() {
        if (sExecutor == null) {
            sExecutor = getDefaultExecutor();
        }
        return sExecutor;
    }

    static int getWarmingTime() {
        return sWarningTime;
    }

    static boolean shouldShowToastToAlarm() {
        return sShowToastToAlarm;
    }

    static Context getContext() {
        return sContext;
    }

    private static ThreadFactory getDefaultThreadFactory() {
        return new ThreadFactory() {
            private final AtomicInteger mCount = new AtomicInteger(1);

            public Thread newThread(Runnable runnable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Alpha Thread #");
                stringBuilder.append(this.mCount.getAndIncrement());
                return new Thread(runnable, stringBuilder.toString());
            }
        };
    }

    private static ExecutorService getDefaultExecutor() {
        int i = sCoreThreadNum;
        ExecutorService threadPoolExecutor = new ThreadPoolExecutor(i, i, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
