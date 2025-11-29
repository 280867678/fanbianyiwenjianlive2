package com.download.library;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.download.library.p */
/* loaded from: classes.dex */
public final class C4107p {

    /* renamed from: a */
    private static volatile Executor f15268a;

    /* renamed from: b */
    private static volatile Executor f15269b;

    /* renamed from: c */
    private static volatile Executor f15270c;

    /* renamed from: d */
    protected static final Executor f15271d = new ExecutorC4117v();

    /* renamed from: com.download.library.p$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4108a implements ThreadFactory {
        ThreadFactoryC4108a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$b */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4109b implements ThreadFactory {
        ThreadFactoryC4109b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: com.download.library.p$c */
    /* loaded from: classes.dex */
    static class ThreadFactoryC4110c implements ThreadFactory {
        ThreadFactoryC4110c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable);
        }
    }

    /* renamed from: a */
    public static Executor m13676a() {
        return f15271d;
    }

    /* renamed from: b */
    public static Executor m13675b() {
        if (f15268a != null) {
            return f15268a;
        }
        synchronized (C4107p.class) {
            if (f15268a == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4108a());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15268a = threadPoolExecutor;
            }
        }
        return f15268a;
    }

    /* renamed from: c */
    public static Executor m13674c() {
        if (f15269b != null) {
            return f15269b;
        }
        synchronized (C4107p.class) {
            if (f15269b == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4109b());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15269b = threadPoolExecutor;
            }
        }
        return f15269b;
    }

    /* renamed from: d */
    public static Executor m13673d() {
        if (f15270c != null) {
            return f15270c;
        }
        synchronized (C4107p.class) {
            if (f15270c == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4110c());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                f15270c = threadPoolExecutor;
            }
        }
        return f15270c;
    }
}
