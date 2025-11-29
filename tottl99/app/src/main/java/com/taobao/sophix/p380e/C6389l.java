package com.taobao.sophix.p380e;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.e.l */
/* loaded from: classes.dex */
public class C6389l {

    /* renamed from: a */
    private static volatile ScheduledThreadPoolExecutor f23581a;

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f23582b;

    /* renamed from: c */
    private static final AtomicInteger f23583c = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.sophix.e.l$a */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6390a implements ThreadFactory {

        /* renamed from: a */
        private String f23584a;

        public ThreadFactoryC6390a(String str) {
            this.f23584a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int andIncrement = C6389l.f23583c.getAndIncrement();
            Thread thread = new Thread(runnable, this.f23584a + andIncrement);
            thread.setPriority(5);
            return thread;
        }
    }

    /* renamed from: a */
    public static void m27519a(Runnable runnable) {
        try {
            m27522c().execute(runnable);
        } catch (Throwable th) {
            C6380e.m27487b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m27520a(Runnable runnable, long j) {
        try {
            m27521b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C6380e.m27487b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor m27521b() {
        if (f23581a == null) {
            synchronized (C6389l.class) {
                if (f23581a == null) {
                    f23581a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6390a("Sophix-Load"));
                    f23581a.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f23581a.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f23581a;
    }

    /* renamed from: c */
    private static ScheduledThreadPoolExecutor m27522c() {
        if (f23582b == null) {
            synchronized (C6389l.class) {
                if (f23582b == null) {
                    f23582b = new ScheduledThreadPoolExecutor(4, new ThreadFactoryC6390a("Sophix-Report"));
                    f23582b.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f23582b.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f23582b;
    }
}
