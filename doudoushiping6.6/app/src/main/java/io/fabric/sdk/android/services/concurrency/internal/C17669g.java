package io.fabric.sdk.android.services.concurrency.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* renamed from: io.fabric.sdk.android.services.concurrency.internal.g */
/* loaded from: classes.dex */
public class C17669g extends ScheduledThreadPoolExecutor {

    /* renamed from: a */
    private final AbstractC17667e f56053a;

    /* renamed from: b */
    private final AbstractC17663a f56054b;

    public C17669g(int i, AbstractC17667e eVar, AbstractC17663a aVar) {
        this(i, Executors.defaultThreadFactory(), eVar, aVar);
    }

    public C17669g(int i, ThreadFactory threadFactory, AbstractC17667e eVar, AbstractC17663a aVar) {
        super(i, threadFactory);
        if (eVar == null) {
            throw new NullPointerException("retry policy must not be null");
        } else if (aVar != null) {
            this.f56053a = eVar;
            this.f56054b = aVar;
        } else {
            throw new NullPointerException("backoff must not be null");
        }
    }

    /* renamed from: a */
    public Future<?> m17694a(Runnable runnable) {
        return m17690b(Executors.callable(runnable));
    }

    /* renamed from: a */
    public <T> Future<T> m17693a(Runnable runnable, T t) {
        return m17690b(Executors.callable(runnable, t));
    }

    /* renamed from: a */
    public <T> Future<T> m17692a(Callable<T> callable) {
        return m17690b(callable);
    }

    /* renamed from: b */
    private <T> Future<T> m17690b(Callable<T> callable) {
        if (callable != null) {
            RunnableC17666d dVar = new RunnableC17666d(callable, new C17668f(this.f56054b, this.f56053a), this);
            execute(dVar);
            return dVar;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public AbstractC17667e m17695a() {
        return this.f56053a;
    }

    /* renamed from: b */
    public AbstractC17663a m17691b() {
        return this.f56054b;
    }
}
