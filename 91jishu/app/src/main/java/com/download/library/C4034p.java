package com.download.library;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.download.library.p */
/* loaded from: classes.dex */
public final class C4034p {

    /* renamed from: a */
    private static volatile Executor f15095a;

    /* renamed from: b */
    private static volatile Executor f15096b;

    /* renamed from: c */
    private static volatile Executor f15097c;

    /* renamed from: d */
    protected static final Executor f15098d = new ExecutorC4044v();

    /* renamed from: com.download.library.p$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4035a implements ThreadFactory {
        ThreadFactoryC4035a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$b */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4036b implements ThreadFactory {
        ThreadFactoryC4036b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$c */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4037c implements ThreadFactory {
        ThreadFactoryC4037c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: a */
    public static Executor m12765a() {
        return f15098d;
    }

    /* renamed from: b */
    public static Executor m12764b() {
        if (f15095a != null) {
            return f15095a;
        }
        synchronized (C4034p.class) {
            if (f15095a == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4035a());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15095a = threadPoolExecutor;
            }
        }
        return f15095a;
    }

    /* renamed from: c */
    public static Executor m12763c() {
        if (f15096b != null) {
            return f15096b;
        }
        synchronized (C4034p.class) {
            if (f15096b == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4036b());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15096b = threadPoolExecutor;
            }
        }
        return f15096b;
    }

    /* renamed from: d */
    public static Executor m12762d() {
        if (f15097c != null) {
            return f15097c;
        }
        synchronized (C4034p.class) {
            if (f15097c == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4037c());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15097c = threadPoolExecutor;
            }
        }
        return f15097c;
    }
}
