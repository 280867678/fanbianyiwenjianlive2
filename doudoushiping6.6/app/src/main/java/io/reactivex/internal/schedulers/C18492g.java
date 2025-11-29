package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.AbstractC17832a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.schedulers.g */
/* loaded from: classes3.dex */
public class C18492g extends AbstractC17743ah.AbstractC17746c implements AbstractC17789b {

    /* renamed from: a */
    volatile boolean f58874a;

    /* renamed from: b */
    private final ScheduledExecutorService f58875b;

    public C18492g(ThreadFactory threadFactory) {
        this.f58875b = C18496j.m16619a(threadFactory);
    }

    @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
        return mo16603a(runnable, 0L, null);
    }

    @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
        if (this.f58874a) {
            return EmptyDisposable.INSTANCE;
        }
        return m16626a(runnable, j, timeUnit, (AbstractC17832a) null);
    }

    /* renamed from: b */
    public AbstractC17789b m16623b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(C17793a.m17091a(runnable));
        try {
            if (j <= 0) {
                future = this.f58875b.submit(scheduledDirectTask);
            } else {
                future = this.f58875b.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            C17793a.m17090a(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* renamed from: b */
    public AbstractC17789b m16624b(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = C17793a.m17091a(runnable);
        if (j2 <= 0) {
            CallableC18486d dVar = new CallableC18486d(a, this.f58875b);
            try {
                if (j <= 0) {
                    future = this.f58875b.submit(dVar);
                } else {
                    future = this.f58875b.schedule(dVar, j, timeUnit);
                }
                dVar.m16636a(future);
                return dVar;
            } catch (RejectedExecutionException e) {
                C17793a.m17090a(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(a);
            try {
                scheduledDirectPeriodicTask.setFuture(this.f58875b.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                C17793a.m17090a(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    @AbstractC17758e
    /* renamed from: a */
    public ScheduledRunnable m16626a(Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit, @AbstractC17759f AbstractC17832a aVar) {
        Future<?> future;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(C17793a.m17091a(runnable), aVar);
        if (aVar != null && !aVar.mo16997a(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                future = this.f58875b.submit((Callable) scheduledRunnable);
            } else {
                future = this.f58875b.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.setFuture(future);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.mo16994b(scheduledRunnable);
            }
            C17793a.m17090a(e);
        }
        return scheduledRunnable;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        if (!this.f58874a) {
            this.f58874a = true;
            this.f58875b.shutdownNow();
        }
    }

    /* renamed from: b */
    public void m16625b() {
        if (!this.f58874a) {
            this.f58874a = true;
            this.f58875b.shutdown();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f58874a;
    }
}
