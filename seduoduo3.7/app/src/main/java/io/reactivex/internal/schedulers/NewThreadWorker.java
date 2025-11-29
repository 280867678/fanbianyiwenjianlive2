package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class NewThreadWorker extends Scheduler.Worker implements Disposable {

    /* renamed from: a */
    public final ScheduledExecutorService f39673a;

    /* renamed from: b */
    public volatile boolean f39674b;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f39673a = SchedulerPoolFactory.m4760a(threadFactory);
    }

    @Override // io.reactivex.Scheduler.Worker
    @NonNull
    /* renamed from: a */
    public Disposable mo4525a(@NonNull Runnable runnable) {
        return mo4524a(runnable, 0L, null);
    }

    /* renamed from: b */
    public Disposable m4765b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m4587a(runnable));
        try {
            if (j <= 0) {
                future = this.f39673a.submit(scheduledDirectTask);
            } else {
                future = this.f39673a.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.m4785a(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m4582b(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39674b;
    }

    @Override // io.reactivex.Scheduler.Worker
    @NonNull
    /* renamed from: a */
    public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
        if (this.f39674b) {
            return EmptyDisposable.INSTANCE;
        }
        return m4768a(runnable, j, timeUnit, (DisposableContainer) null);
    }

    @NonNull
    /* renamed from: a */
    public ScheduledRunnable m4768a(Runnable runnable, long j, @NonNull TimeUnit timeUnit, @Nullable DisposableContainer disposableContainer) {
        Future<?> future;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m4587a(runnable), disposableContainer);
        if (disposableContainer != null && !disposableContainer.mo5602b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                future = this.f39673a.submit((Callable) scheduledRunnable);
            } else {
                future = this.f39673a.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.m4764a(future);
        } catch (RejectedExecutionException e) {
            if (disposableContainer != null) {
                disposableContainer.mo5604a(scheduledRunnable);
            }
            RxJavaPlugins.m4582b(e);
        }
        return scheduledRunnable;
    }

    /* renamed from: b */
    public Disposable m4766b(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = RxJavaPlugins.m4587a(runnable);
        if (j2 <= 0) {
            InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(a, this.f39673a);
            try {
                if (j <= 0) {
                    future = this.f39673a.submit(instantPeriodicTask);
                } else {
                    future = this.f39673a.schedule(instantPeriodicTask, j, timeUnit);
                }
                instantPeriodicTask.m4778a(future);
                return instantPeriodicTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.m4582b(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(a);
            try {
                scheduledDirectPeriodicTask.m4785a(this.f39673a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                RxJavaPlugins.m4582b(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        if (!this.f39674b) {
            this.f39674b = true;
            this.f39673a.shutdownNow();
        }
    }

    /* renamed from: b */
    public void m4767b() {
        if (!this.f39674b) {
            this.f39674b = true;
            this.f39673a.shutdown();
        }
    }
}
