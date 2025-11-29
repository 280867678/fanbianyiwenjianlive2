package com.download.library;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.download.library.p */
/* loaded from: classes.dex */
public final class C4013p {

    /* renamed from: a */
    private static volatile Executor f15084a;

    /* renamed from: b */
    private static volatile Executor f15085b;

    /* renamed from: c */
    private static volatile Executor f15086c;

    /* renamed from: d */
    protected static final Executor f15087d = new ExecutorC4023v();

    /* renamed from: com.download.library.p$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4014a implements ThreadFactory {
        ThreadFactoryC4014a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$b */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4015b implements ThreadFactory {
        ThreadFactoryC4015b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$c */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4016c implements ThreadFactory {
        ThreadFactoryC4016c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: a */
    public static Executor m17650a() {
        return f15087d;
    }

    /* renamed from: b */
    public static Executor m17651b() {
        if (f15084a != null) {
            return f15084a;
        }
        synchronized (C4013p.class) {
            if (f15084a == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4014a());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15084a = threadPoolExecutor;
            }
        }
        return f15084a;
    }

    /* renamed from: c */
    public static Executor m17652c() {
        if (f15085b != null) {
            return f15085b;
        }
        synchronized (C4013p.class) {
            if (f15085b == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4015b());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15085b = threadPoolExecutor;
            }
        }
        return f15085b;
    }

    /* renamed from: d */
    public static Executor m17653d() {
        if (f15086c != null) {
            return f15086c;
        }
        synchronized (C4013p.class) {
            if (f15086c == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4016c());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15086c = threadPoolExecutor;
            }
        }
        return f15086c;
    }
}
