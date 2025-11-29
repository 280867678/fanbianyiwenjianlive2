package com.taobao.sophix.p384e;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.e.l */
/* loaded from: classes.dex */
public class C6758l {

    /* renamed from: a */
    private static volatile ScheduledThreadPoolExecutor f26496a;

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f26497b;

    /* renamed from: c */
    private static final AtomicInteger f26498c = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.sophix.e.l$a */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6759a implements ThreadFactory {

        /* renamed from: a */
        private String f26499a;

        public ThreadFactoryC6759a(String str) {
            this.f26499a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int andIncrement = C6758l.f26498c.getAndIncrement();
            Thread thread = new Thread(runnable, this.f26499a + andIncrement);
            thread.setPriority(5);
            return thread;
        }
    }

    /* renamed from: a */
    public static void m4714a(Runnable runnable) {
        try {
            m4711c().execute(runnable);
        } catch (Throwable th) {
            C6749e.m4745b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m4713a(Runnable runnable, long j) {
        try {
            m4712b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C6749e.m4745b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor m4712b() {
        if (f26496a == null) {
            synchronized (C6758l.class) {
                if (f26496a == null) {
                    f26496a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6759a("Sophix-Load"));
                    f26496a.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f26496a.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f26496a;
    }

    /* renamed from: c */
    private static ScheduledThreadPoolExecutor m4711c() {
        if (f26497b == null) {
            synchronized (C6758l.class) {
                if (f26497b == null) {
                    f26497b = new ScheduledThreadPoolExecutor(4, new ThreadFactoryC6759a("Sophix-Report"));
                    f26497b.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f26497b.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f26497b;
    }
}
