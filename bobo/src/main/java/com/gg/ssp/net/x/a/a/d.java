package com.gg.ssp.net.x.a.a;

import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PriorityExecutor */
public class d implements Executor {
    private static final AtomicLong a = new AtomicLong(0);
    private static final ThreadFactory b = new e();
    private static final Comparator<Runnable> c = new f();
    private static final Comparator<Runnable> d = new g();
    private final ThreadPoolExecutor e;

    public d(boolean z) {
        this(5, z);
    }

    public d(int i, boolean z) {
        this.e = new ThreadPoolExecutor(i, 256, 1, TimeUnit.SECONDS, new PriorityBlockingQueue(256, z ? c : d), b);
    }

    public boolean a() {
        return this.e.getActiveCount() >= this.e.getCorePoolSize();
    }

    public void execute(Runnable runnable) {
        if (runnable instanceof h) {
            ((h) runnable).a = a.getAndIncrement();
        }
        this.e.execute(runnable);
    }
}
