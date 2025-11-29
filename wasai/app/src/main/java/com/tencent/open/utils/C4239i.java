package com.tencent.open.utils;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.i */
/* loaded from: classes.dex */
public final class C4239i {

    /* renamed from: c */
    private static Handler f19008c;

    /* renamed from: d */
    private static HandlerThread f19009d;

    /* renamed from: b */
    private static Object f19007b = new Object();

    /* renamed from: a */
    public static final Executor f19006a = m5469c();

    /* renamed from: c */
    private static Executor m5469c() {
        Executor threadPoolExecutor;
        if (Build.VERSION.SDK_INT >= 11) {
            threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        } else {
            try {
                Field declaredField = AsyncTask.class.getDeclaredField("sExecutor");
                declaredField.setAccessible(true);
                threadPoolExecutor = (Executor) declaredField.get(null);
            } catch (Exception unused) {
                threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            }
        }
        if (threadPoolExecutor instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) threadPoolExecutor).setCorePoolSize(3);
        }
        return threadPoolExecutor;
    }

    /* renamed from: a */
    public static Handler m5472a() {
        if (f19008c == null) {
            synchronized (C4239i.class) {
                f19009d = new HandlerThread("SDK_SUB");
                f19009d.start();
                f19008c = new Handler(f19009d.getLooper());
            }
        }
        return f19008c;
    }

    /* renamed from: a */
    public static void m5471a(Runnable runnable) {
        m5472a().post(runnable);
    }

    /* renamed from: b */
    public static Executor m5470b() {
        return new ExecutorC4241a();
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.utils.i$a */
    /* loaded from: classes.dex */
    private static class ExecutorC4241a implements Executor {

        /* renamed from: a */
        final Queue<Runnable> f19010a;

        /* renamed from: b */
        Runnable f19011b;

        private ExecutorC4241a() {
            this.f19010a = new LinkedList();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.f19010a.offer(new Runnable() { // from class: com.tencent.open.utils.i.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        ExecutorC4241a.this.m5468a();
                    }
                }
            });
            if (this.f19011b == null) {
                m5468a();
            }
        }

        /* renamed from: a */
        protected synchronized void m5468a() {
            Runnable poll = this.f19010a.poll();
            this.f19011b = poll;
            if (poll != null) {
                C4239i.f19006a.execute(this.f19011b);
            }
        }
    }
}
