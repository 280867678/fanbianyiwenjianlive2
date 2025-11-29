package com.alibaba.android.alpha;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class AlphaConfig {
    private static Context sContext = null;
    private static ExecutorService sExecutor = null;
    private static boolean sIsLoggable = true;
    private static ThreadFactory sThreadFactory;
    private static int sCoreThreadNum = Runtime.getRuntime().availableProcessors();
    private static int sWarningTime = 400;
    private static boolean sShowToastToAlarm = false;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isLoggable() {
        return sIsLoggable;
    }

    static ThreadFactory getThreadFactory() {
        if (sThreadFactory == null) {
            sThreadFactory = getDefaultThreadFactory();
        }
        return sThreadFactory;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ExecutorService getExecutor() {
        if (sExecutor == null) {
            sExecutor = getDefaultExecutor();
        }
        return sExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getWarmingTime() {
        return sWarningTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean shouldShowToastToAlarm() {
        return sShowToastToAlarm;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Context getContext() {
        return sContext;
    }

    private static ThreadFactory getDefaultThreadFactory() {
        return new ThreadFactory() { // from class: com.alibaba.android.alpha.AlphaConfig.1
            private final AtomicInteger mCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "Alpha Thread #" + this.mCount.getAndIncrement());
            }
        };
    }

    private static ExecutorService getDefaultExecutor() {
        int i = sCoreThreadNum;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
