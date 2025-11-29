package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.launch.a */
/* loaded from: classes.dex */
public class C4145a {

    /* renamed from: a */
    private static final String f15332a = "com.efs.sdk.launch.a";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f15333b;

    /* renamed from: c */
    private static ThreadFactory f15334c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* renamed from: a */
        private AtomicInteger f15335a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f15335a.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m12505a() {
        if (f15333b == null) {
            synchronized (C4145a.class) {
                if (f15333b == null) {
                    f15333b = new ScheduledThreadPoolExecutor(4, f15334c);
                }
            }
        }
        return f15333b;
    }

    /* renamed from: a */
    public static void m12504a(Runnable runnable) {
        try {
            m12505a().execute(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
