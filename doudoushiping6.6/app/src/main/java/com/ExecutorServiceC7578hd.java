package com;

import android.text.TextUtils;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۢۢۢۢۖۢۢۢۖۖۢۖۖۖۖۖۢۢۢۢۢۢۖۢۖۢۢۢۖ */
/* renamed from: com.hd */
/* loaded from: classes6.dex */
public final class ExecutorServiceC7578hd implements ExecutorService {

    /* renamed from: b */
    public static final long f25323b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c */
    public static volatile int f25324c;

    /* renamed from: a */
    public final ExecutorService f25325a;

    public ExecutorServiceC7578hd(ExecutorService executorService) {
        this.f25325a = executorService;
    }

    /* renamed from: a */
    public static int m44544a() {
        if (f25324c == 0) {
            f25324c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return f25324c;
    }

    /* renamed from: b */
    public static ExecutorServiceC7578hd m44543b() {
        AbstractC7576hb hbVar = AbstractC7576hb.f25322b;
        if (!TextUtils.isEmpty("disk-cache")) {
            return new ExecutorServiceC7578hd(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC7575ha("disk-cache", hbVar, true)));
        }
        throw new IllegalArgumentException(C7565hQ.m44560a("Name must be non-null and non-empty, but given: ", "disk-cache"));
    }

    /* renamed from: c */
    public static ExecutorServiceC7578hd m44542c() {
        AbstractC7576hb hbVar = AbstractC7576hb.f25322b;
        int a = m44544a();
        if (!TextUtils.isEmpty("source")) {
            return new ExecutorServiceC7578hd(new ThreadPoolExecutor(a, a, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC7575ha("source", hbVar, false)));
        }
        throw new IllegalArgumentException(C7565hQ.m44560a("Name must be non-null and non-empty, but given: ", "source"));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f25325a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f25325a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f25325a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f25325a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f25325a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f25325a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f25325a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f25325a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f25325a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f25325a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f25325a.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f25325a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f25325a.submit(callable);
    }

    public String toString() {
        return this.f25325a.toString();
    }
}
