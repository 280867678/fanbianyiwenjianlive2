package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.launch.a */
/* loaded from: classes.dex */
public class C4218a {

    /* renamed from: a */
    private static final String f15505a = "com.efs.sdk.launch.a";

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f15506b;

    /* renamed from: c */
    private static ThreadFactory f15507c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* renamed from: a */
        private AtomicInteger f15508a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f15508a.addAndGet(1));
            return thread;
        }
    };

    /* renamed from: a */
    private static ScheduledThreadPoolExecutor m13416a() {
        if (f15506b == null) {
            synchronized (C4218a.class) {
                if (f15506b == null) {
                    f15506b = new ScheduledThreadPoolExecutor(4, f15507c);
                }
            }
        }
        return f15506b;
    }

    /* renamed from: a */
    public static void m13415a(Runnable runnable) {
        try {
            m13416a().execute(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
