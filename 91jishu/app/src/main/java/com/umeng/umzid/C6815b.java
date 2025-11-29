package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.umzid.b */
/* loaded from: classes.dex */
public class C6815b {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f28284a;

    /* renamed from: b */
    public static ThreadFactory f28285b = new ThreadFactoryC6816a();

    /* renamed from: com.umeng.umzid.b$a */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6816a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f28286a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("ZIDThreadPoolExecutor" + this.f28286a.addAndGet(1));
            return thread;
        }
    }

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m2793a() {
        if (f28284a == null) {
            synchronized (C6815b.class) {
                if (f28284a == null) {
                    f28284a = new ScheduledThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 4, f28285b);
                }
            }
        }
        return f28284a;
    }

    /* renamed from: a */
    public static void m2792a(Runnable runnable) {
        try {
            m2793a().execute(runnable);
        } catch (Throwable unused) {
            Log.e("com.umeng.umzid.b", "UmengThreadPoolExecutorFactory execute exception");
        }
    }
}
