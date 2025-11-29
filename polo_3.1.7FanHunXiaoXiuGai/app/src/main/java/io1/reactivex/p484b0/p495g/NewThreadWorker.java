package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.ScheduledDirectPeriodicTask;
import io.reactivex.internal.schedulers.ScheduledDirectTask;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.p484b0.p485a.DisposableContainer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.g.e */
/* loaded from: classes2.dex */
public class NewThreadWorker extends AbstractC6211s.AbstractC6214c implements Disposable {

    /* renamed from: b */
    public final ScheduledExecutorService f20725b;

    /* renamed from: c */
    public volatile boolean f20726c;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f20725b = SchedulerPoolFactory.m651a(threadFactory);
    }

    @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
    /* renamed from: a */
    public Disposable mo464a(Runnable runnable) {
        return mo450a(runnable, 0L, null);
    }

    /* renamed from: b */
    public Disposable m653b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m590a(runnable));
        try {
            if (j <= 0) {
                future = this.f20725b.submit(scheduledDirectTask);
            } else {
                future = this.f20725b.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m586b(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        if (!this.f20726c) {
            this.f20726c = true;
            this.f20725b.shutdownNow();
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20726c;
    }

    @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
    /* renamed from: a */
    public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.f20726c) {
            return EmptyDisposable.INSTANCE;
        }
        return m655a(runnable, j, timeUnit, (DisposableContainer) null);
    }

    /* renamed from: a */
    public ScheduledRunnable m655a(Runnable runnable, long j, TimeUnit timeUnit, DisposableContainer aVar) {
        Future<?> future;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m590a(runnable), aVar);
        if (aVar != null && !aVar.mo446b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                future = this.f20725b.submit((Callable) scheduledRunnable);
            } else {
                future = this.f20725b.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.setFuture(future);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.mo447a(scheduledRunnable);
            }
            RxJavaPlugins.m586b(e);
        }
        return scheduledRunnable;
    }

    /* renamed from: b */
    public Disposable m654b(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = RxJavaPlugins.m590a(runnable);
        if (j2 <= 0) {
            InstantPeriodicTask bVar = new InstantPeriodicTask(a, this.f20725b);
            try {
                if (j <= 0) {
                    future = this.f20725b.submit(bVar);
                } else {
                    future = this.f20725b.schedule(bVar, j, timeUnit);
                }
                bVar.m666a(future);
                return bVar;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.m586b(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(a);
            try {
                scheduledDirectPeriodicTask.setFuture(this.f20725b.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                RxJavaPlugins.m586b(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    /* renamed from: a */
    public void m656a() {
        if (!this.f20726c) {
            this.f20726c = true;
            this.f20725b.shutdown();
        }
    }
}
