package org.xutils.common.task;

import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class PriorityExecutor implements Executor {
    private static final AtomicLong b = new AtomicLong(0);
    private static final ThreadFactory c = new a();
    private static final Comparator<Runnable> d = new b();
    private static final Comparator<Runnable> e = new c();
    private final ThreadPoolExecutor a;

    /* loaded from: classes2.dex */
    static class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "xTID#" + this.a.getAndIncrement());
        }
    }

    /* loaded from: classes2.dex */
    static class b implements Comparator<Runnable> {
        b() {
        }

        /* renamed from: a */
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof org.xutils.common.task.a) || !(runnable2 instanceof org.xutils.common.task.a)) {
                return 0;
            }
            org.xutils.common.task.a aVar = (org.xutils.common.task.a) runnable;
            org.xutils.common.task.a aVar2 = (org.xutils.common.task.a) runnable2;
            int ordinal = aVar.b.ordinal() - aVar2.b.ordinal();
            return ordinal == 0 ? (int) (aVar.a - aVar2.a) : ordinal;
        }
    }

    /* loaded from: classes2.dex */
    static class c implements Comparator<Runnable> {
        c() {
        }

        /* renamed from: a */
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof org.xutils.common.task.a) || !(runnable2 instanceof org.xutils.common.task.a)) {
                return 0;
            }
            org.xutils.common.task.a aVar = (org.xutils.common.task.a) runnable;
            org.xutils.common.task.a aVar2 = (org.xutils.common.task.a) runnable2;
            int ordinal = aVar.b.ordinal() - aVar2.b.ordinal();
            return ordinal == 0 ? (int) (aVar2.a - aVar.a) : ordinal;
        }
    }

    public PriorityExecutor(boolean z) {
        this(5, z);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof org.xutils.common.task.a) {
            ((org.xutils.common.task.a) runnable).a = b.getAndIncrement();
        }
        this.a.execute(runnable);
    }

    public int getPoolSize() {
        return this.a.getCorePoolSize();
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.a;
    }

    public boolean isBusy() {
        return this.a.getActiveCount() >= this.a.getCorePoolSize();
    }

    public void setPoolSize(int i) {
        if (i > 0) {
            this.a.setCorePoolSize(i);
        }
    }

    public PriorityExecutor(int i, boolean z) {
        this.a = new ThreadPoolExecutor(i, 256, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue(256, z ? d : e), c);
    }
}
