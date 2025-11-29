package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.umzid.b */
/* loaded from: classes.dex */
public class C6788b {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f25435a;

    /* renamed from: b */
    public static ThreadFactory f25436b = new ThreadFactoryC6789a();

    /* renamed from: com.umeng.umzid.b$a */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6789a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f25437a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("ZIDThreadPoolExecutor" + this.f25437a.addAndGet(1));
            return thread;
        }
    }

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m29524a() {
        if (f25435a == null) {
            synchronized (C6788b.class) {
                if (f25435a == null) {
                    f25435a = new ScheduledThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 4, f25436b);
                }
            }
        }
        return f25435a;
    }

    /* renamed from: a */
    public static void m29525a(Runnable runnable) {
        try {
            m29524a().execute(runnable);
        } catch (Throwable unused) {
            Log.e("com.umeng.umzid.b", "UmengThreadPoolExecutorFactory execute exception");
        }
    }
}
