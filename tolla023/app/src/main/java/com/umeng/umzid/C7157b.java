package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.umeng.umzid.b */
/* loaded from: classes2.dex */
public class C7157b {

    /* renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f29042a;

    /* renamed from: b */
    public static ThreadFactory f29043b = new ThreadFactoryC7158a();

    /* renamed from: com.umeng.umzid.b$a */
    /* loaded from: classes2.dex */
    public static class ThreadFactoryC7158a implements ThreadFactory {

        /* renamed from: a */
        public AtomicInteger f29044a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("ZIDThreadPoolExecutor" + this.f29044a.addAndGet(1));
            return thread;
        }
    }

    /* renamed from: a */
    public static ScheduledThreadPoolExecutor m2922a() {
        if (f29042a == null) {
            synchronized (C7157b.class) {
                if (f29042a == null) {
                    f29042a = new ScheduledThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 4, f29043b);
                }
            }
        }
        return f29042a;
    }

    /* renamed from: a */
    public static void m2921a(Runnable runnable) {
        try {
            m2922a().execute(runnable);
        } catch (Throwable unused) {
            Log.e("com.umeng.umzid.b", "UmengThreadPoolExecutorFactory execute exception");
        }
    }
}
