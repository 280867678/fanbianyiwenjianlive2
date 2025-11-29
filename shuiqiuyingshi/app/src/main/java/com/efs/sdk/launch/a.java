package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1257a = "com.efs.sdk.launch.a";

    /* renamed from: b  reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f1258b;
    private static ThreadFactory c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* renamed from: a  reason: collision with root package name */
        private AtomicInteger f1259a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f1259a.addAndGet(1));
            return thread;
        }
    };

    private static ScheduledThreadPoolExecutor a() {
        if (f1258b == null) {
            synchronized (a.class) {
                if (f1258b == null) {
                    f1258b = new ScheduledThreadPoolExecutor(4, c);
                }
            }
        }
        return f1258b;
    }

    public static void a(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
