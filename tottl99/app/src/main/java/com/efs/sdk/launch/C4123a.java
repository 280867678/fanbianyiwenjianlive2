package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.launch.a */
/* loaded from: classes.dex */
public class C4123a {

    /* renamed from: a */
    private static final String f15320a = "com.efs.sdk.launch.a";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f15321b;

    /* renamed from: c */
    private static ThreadFactory f15322c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* renamed from: a */
        private AtomicInteger f15323a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f15323a.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m17930a() {
        if (f15321b == null) {
            synchronized (C4123a.class) {
                if (f15321b == null) {
                    f15321b = new ScheduledThreadPoolExecutor(4, f15322c);
                }
            }
        }
        return f15321b;
    }

    /* renamed from: a */
    public static void m17931a(Runnable runnable) {
        try {
            m17930a().execute(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
