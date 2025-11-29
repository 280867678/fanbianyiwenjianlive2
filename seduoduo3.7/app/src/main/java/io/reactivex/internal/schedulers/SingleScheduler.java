package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleScheduler extends Scheduler {

    /* renamed from: d */
    public final ThreadFactory f39707d;

    /* renamed from: e */
    public final AtomicReference<ScheduledExecutorService> f39708e;

    /* renamed from: c */
    public static final ScheduledExecutorService f39706c = Executors.newScheduledThreadPool(0);

    /* renamed from: b */
    public static final RxThreadFactory f39705b = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    static {
        f39706c.shutdown();
    }

    public SingleScheduler() {
        this(f39705b);
    }

    /* renamed from: a */
    public static ScheduledExecutorService m4752a(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.m4760a(threadFactory);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new ScheduledWorker(this.f39708e.get());
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        this.f39708e = new AtomicReference<>();
        this.f39707d = threadFactory;
        this.f39708e.lazySet(m4752a(threadFactory));
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m4587a(runnable));
        try {
            if (j <= 0) {
                future = this.f39708e.get().submit(scheduledDirectTask);
            } else {
                future = this.f39708e.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.m4785a(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m4582b(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4753a(@NonNull Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = RxJavaPlugins.m4587a(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f39708e.get();
            InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(a, scheduledExecutorService);
            try {
                if (j <= 0) {
                    future = scheduledExecutorService.submit(instantPeriodicTask);
                } else {
                    future = scheduledExecutorService.schedule(instantPeriodicTask, j, timeUnit);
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
                scheduledDirectPeriodicTask.m4785a(this.f39708e.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                RxJavaPlugins.m4582b(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ScheduledWorker extends Scheduler.Worker {

        /* renamed from: a */
        public final ScheduledExecutorService f39709a;

        /* renamed from: b */
        public final CompositeDisposable f39710b = new CompositeDisposable();

        /* renamed from: c */
        public volatile boolean f39711c;

        public ScheduledWorker(ScheduledExecutorService scheduledExecutorService) {
            this.f39709a = scheduledExecutorService;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            Future<?> future;
            if (this.f39711c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m4587a(runnable), this.f39710b);
            this.f39710b.mo5602b(scheduledRunnable);
            try {
                if (j <= 0) {
                    future = this.f39709a.submit((Callable) scheduledRunnable);
                } else {
                    future = this.f39709a.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.m4764a(future);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                mo124a();
                RxJavaPlugins.m4582b(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39711c;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f39711c) {
                this.f39711c = true;
                this.f39710b.mo124a();
            }
        }
    }
}
