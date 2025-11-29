package com.amap.api.p213a.p214a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.a.a.em */
/* loaded from: classes.dex */
public class ThreadUtil {

    /* renamed from: c */
    private static volatile ThreadUtil f9441c;

    /* renamed from: a */
    private BlockingQueue<Runnable> f9442a = new LinkedBlockingQueue();

    /* renamed from: b */
    private ExecutorService f9443b;

    /* renamed from: a */
    public static ThreadUtil m15451a() {
        if (f9441c == null) {
            synchronized (ThreadUtil.class) {
                if (f9441c == null) {
                    f9441c = new ThreadUtil();
                }
            }
        }
        return f9441c;
    }

    /* renamed from: b */
    public static void m15449b() {
        if (f9441c != null) {
            try {
                f9441c.f9443b.shutdownNow();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            f9441c.f9443b = null;
            f9441c = null;
        }
    }

    private ThreadUtil() {
        this.f9443b = null;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.f9443b = new ThreadPoolExecutor(availableProcessors, availableProcessors * 2, 1, TimeUnit.SECONDS, this.f9442a, new NamedThreadFactory("AMapThreadUtil"), new ThreadPoolExecutor.AbortPolicy());
    }

    /* renamed from: a */
    public void m15450a(Runnable runnable) {
        ExecutorService executorService = this.f9443b;
        if (executorService != null) {
            try {
                executorService.execute(runnable);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
