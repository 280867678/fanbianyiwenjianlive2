package org.xutils.common.task;

import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class PriorityExecutor implements Executor {

    /* renamed from: a */
    private static final int f66798a = 5;

    /* renamed from: b */
    private static final int f66799b = 256;

    /* renamed from: c */
    private static final int f66800c = 1;

    /* renamed from: d */
    private static final AtomicLong f66801d = new AtomicLong(0);

    /* renamed from: e */
    private static final ThreadFactory f66802e = new ThreadFactory() { // from class: org.xutils.common.task.PriorityExecutor.1

        /* renamed from: a */
        private final AtomicInteger f66806a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "xTID#" + this.f66806a.getAndIncrement());
        }
    };

    /* renamed from: f */
    private static final Comparator<Runnable> f66803f = new Comparator<Runnable>() { // from class: org.xutils.common.task.PriorityExecutor.2
        /* renamed from: a */
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof RunnableC21574a) || !(runnable2 instanceof RunnableC21574a)) {
                return 0;
            }
            RunnableC21574a aVar = (RunnableC21574a) runnable;
            RunnableC21574a aVar2 = (RunnableC21574a) runnable2;
            int ordinal = aVar.f66827b.ordinal() - aVar2.f66827b.ordinal();
            return ordinal == 0 ? (int) (aVar.f66826a - aVar2.f66826a) : ordinal;
        }
    };

    /* renamed from: g */
    private static final Comparator<Runnable> f66804g = new Comparator<Runnable>() { // from class: org.xutils.common.task.PriorityExecutor.3
        /* renamed from: a */
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof RunnableC21574a) || !(runnable2 instanceof RunnableC21574a)) {
                return 0;
            }
            RunnableC21574a aVar = (RunnableC21574a) runnable;
            RunnableC21574a aVar2 = (RunnableC21574a) runnable2;
            int ordinal = aVar.f66827b.ordinal() - aVar2.f66827b.ordinal();
            return ordinal == 0 ? (int) (aVar2.f66826a - aVar.f66826a) : ordinal;
        }
    };

    /* renamed from: h */
    private final ThreadPoolExecutor f66805h;

    public PriorityExecutor(boolean z) {
        this(5, z);
    }

    public PriorityExecutor(int i, boolean z) {
        this.f66805h = new ThreadPoolExecutor(i, 256, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue(256, z ? f66803f : f66804g), f66802e);
    }

    public int getPoolSize() {
        return this.f66805h.getCorePoolSize();
    }

    public void setPoolSize(int i) {
        if (i > 0) {
            this.f66805h.setCorePoolSize(i);
        }
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.f66805h;
    }

    public boolean isBusy() {
        return this.f66805h.getActiveCount() >= this.f66805h.getCorePoolSize();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof RunnableC21574a) {
            ((RunnableC21574a) runnable).f66826a = f66801d.getAndIncrement();
        }
        this.f66805h.execute(runnable);
    }
}
