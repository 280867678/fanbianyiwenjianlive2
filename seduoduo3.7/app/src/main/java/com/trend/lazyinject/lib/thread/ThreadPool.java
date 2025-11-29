package com.trend.lazyinject.lib.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ThreadPool {

    /* renamed from: a */
    public static ThreadPool f34009a = new ThreadPool();

    /* renamed from: b */
    public ExecutorService f34010b;

    static {
        f34009a.m7402a();
    }

    /* renamed from: a */
    public Future m7401a(Runnable runnable) {
        return this.f34010b.submit(runnable);
    }

    /* renamed from: a */
    public void m7402a() {
        WorkThreadFactory workThreadFactory = new WorkThreadFactory("thread-pool", 10);
        this.f34010b = new ThreadPoolExecutor(1, 8, 10L, TimeUnit.SECONDS, new LinkedBlockingDeque(), workThreadFactory);
    }
}
