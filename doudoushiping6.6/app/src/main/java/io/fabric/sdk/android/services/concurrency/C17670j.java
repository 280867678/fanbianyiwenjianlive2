package io.fabric.sdk.android.services.concurrency;

import android.annotation.TargetApi;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.fabric.sdk.android.services.concurrency.j */
/* loaded from: classes.dex */
public class C17670j extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final int f56055a = Runtime.getRuntime().availableProcessors();

    /* renamed from: b */
    private static final int f56056b;

    /* renamed from: c */
    private static final int f56057c;

    /* renamed from: d */
    private static final long f56058d = 1;

    static {
        int i = f56055a;
        f56056b = i + 1;
        f56057c = (i * 2) + 1;
    }

    <T extends Runnable & AbstractC17653b & AbstractC17672k & AbstractC17660g> C17670j(int i, int i2, long j, TimeUnit timeUnit, DependencyPriorityBlockingQueue<T> dependencyPriorityBlockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, dependencyPriorityBlockingQueue, threadFactory);
        prestartAllCoreThreads();
    }

    /* renamed from: a */
    public static <T extends Runnable & AbstractC17653b & AbstractC17672k & AbstractC17660g> C17670j m17687a(int i, int i2) {
        return new C17670j(i, i2, 1L, TimeUnit.SECONDS, new DependencyPriorityBlockingQueue(), new ThreadFactoryC17671a(10));
    }

    /* renamed from: a */
    public static C17670j m17688a(int i) {
        return m17687a(i, i);
    }

    /* renamed from: a */
    public static C17670j m17689a() {
        return m17687a(f56056b, f56057c);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t) {
        return new C17659f(runnable, t);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return new C17659f(callable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    @TargetApi(9)
    public void execute(Runnable runnable) {
        if (C17662i.m17718a(runnable)) {
            super.execute(runnable);
        } else {
            super.execute(newTaskFor(runnable, null));
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        AbstractC17672k kVar = (AbstractC17672k) runnable;
        kVar.mo17684b(true);
        kVar.mo17685a(th);
        getQueue().recycleBlockedQueue();
        super.afterExecute(runnable, th);
    }

    /* renamed from: b */
    public DependencyPriorityBlockingQueue getQueue() {
        return (DependencyPriorityBlockingQueue) super.getQueue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: io.fabric.sdk.android.services.concurrency.j$a */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC17671a implements ThreadFactory {

        /* renamed from: a */
        private final int f56059a;

        public ThreadFactoryC17671a(int i) {
            this.f56059a = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(this.f56059a);
            thread.setName("Queue");
            return thread;
        }
    }
}
