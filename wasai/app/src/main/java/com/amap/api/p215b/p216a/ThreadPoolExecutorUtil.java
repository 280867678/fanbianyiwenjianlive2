package com.amap.api.p215b.p216a;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.b.a.d */
/* loaded from: classes.dex */
public class ThreadPoolExecutorUtil {

    /* renamed from: c */
    private static volatile ThreadPoolExecutorUtil f11275c;

    /* renamed from: a */
    private BlockingQueue<Runnable> f11276a = new LinkedBlockingQueue();

    /* renamed from: b */
    private ExecutorService f11277b;

    /* renamed from: a */
    public static ThreadPoolExecutorUtil m13269a() {
        if (f11275c == null) {
            synchronized (ThreadPoolExecutorUtil.class) {
                if (f11275c == null) {
                    f11275c = new ThreadPoolExecutorUtil();
                }
            }
        }
        return f11275c;
    }

    private ThreadPoolExecutorUtil() {
        this.f11277b = null;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.f11277b = new ThreadPoolExecutor(availableProcessors, availableProcessors * 2, 1, TimeUnit.SECONDS, this.f11276a, new ThreadPoolExecutor.AbortPolicy());
    }

    /* renamed from: a */
    public void m13268a(Runnable runnable) {
        ExecutorService executorService = this.f11277b;
        if (executorService != null) {
            executorService.execute(runnable);
        }
    }
}
