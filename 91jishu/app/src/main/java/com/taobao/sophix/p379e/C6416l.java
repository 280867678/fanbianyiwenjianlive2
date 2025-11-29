package com.taobao.sophix.p379e;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.e.l */
/* loaded from: classes.dex */
public class C6416l {

    /* renamed from: a */
    private static volatile ScheduledThreadPoolExecutor f25738a;

    /* renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f25739b;

    /* renamed from: c */
    private static final AtomicInteger f25740c = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.sophix.e.l$a */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6417a implements ThreadFactory {

        /* renamed from: a */
        private String f25741a;

        public ThreadFactoryC6417a(String str) {
            this.f25741a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int andIncrement = C6416l.f25740c.getAndIncrement();
            Thread thread = new Thread(runnable, this.f25741a + andIncrement);
            thread.setPriority(5);
            return thread;
        }
    }

    /* renamed from: a */
    public static void m4585a(Runnable runnable) {
        try {
            m4582c().execute(runnable);
        } catch (Throwable th) {
            C6407e.m4616b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m4584a(Runnable runnable, long j) {
        try {
            m4583b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C6407e.m4616b("ThreadPoolFactory", "executeSingle", th, new Object[0]);
        }
    }

    /* renamed from: b */
    private static ScheduledThreadPoolExecutor m4583b() {
        if (f25738a == null) {
            synchronized (C6416l.class) {
                if (f25738a == null) {
                    f25738a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6417a("Sophix-Load"));
                    f25738a.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f25738a.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f25738a;
    }

    /* renamed from: c */
    private static ScheduledThreadPoolExecutor m4582c() {
        if (f25739b == null) {
            synchronized (C6416l.class) {
                if (f25739b == null) {
                    f25739b = new ScheduledThreadPoolExecutor(4, new ThreadFactoryC6417a("Sophix-Report"));
                    f25739b.setKeepAliveTime(10L, TimeUnit.SECONDS);
                    f25739b.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f25739b;
    }
}
