package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import io.reactivex.internal.schedulers.ScheduledDirectPeriodicTask;
import io.reactivex.internal.schedulers.ScheduledDirectTask;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.g.i */
/* loaded from: classes2.dex */
public final class SingleScheduler extends AbstractC6211s {

    /* renamed from: c */
    public final AtomicReference<ScheduledExecutorService> f20733c;

    /* renamed from: e */
    public static final ScheduledExecutorService f20732e = Executors.newScheduledThreadPool(0);

    /* renamed from: d */
    public static final RxThreadFactory f20731d = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* compiled from: SingleScheduler.java */
    /* renamed from: f.a.b0.g.i$a */
    /* loaded from: classes2.dex */
    public static final class C6195a extends AbstractC6211s.AbstractC6214c {

        /* renamed from: b */
        public final ScheduledExecutorService f20734b;

        /* renamed from: c */
        public final CompositeDisposable f20735c = new CompositeDisposable();

        /* renamed from: d */
        public volatile boolean f20736d;

        public C6195a(ScheduledExecutorService scheduledExecutorService) {
            this.f20734b = scheduledExecutorService;
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> future;
            if (this.f20736d) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.m590a(runnable), this.f20735c);
            this.f20735c.mo446b(scheduledRunnable);
            try {
                if (j <= 0) {
                    future = this.f20734b.submit((Callable) scheduledRunnable);
                } else {
                    future = this.f20734b.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.setFuture(future);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                RxJavaPlugins.m586b(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (!this.f20736d) {
                this.f20736d = true;
                this.f20735c.dispose();
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20736d;
        }
    }

    static {
        f20732e.shutdown();
    }

    public SingleScheduler() {
        this(f20731d);
    }

    /* renamed from: a */
    public static ScheduledExecutorService m645a(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.m651a(threadFactory);
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        this.f20733c = new AtomicReference<>();
        this.f20733c.lazySet(m645a(threadFactory));
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new C6195a(this.f20733c.get());
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo451a(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.m590a(runnable));
        try {
            if (j <= 0) {
                future = this.f20733c.get().submit(scheduledDirectTask);
            } else {
                future = this.f20733c.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m586b(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo466a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = RxJavaPlugins.m590a(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f20733c.get();
            InstantPeriodicTask bVar = new InstantPeriodicTask(a, scheduledExecutorService);
            try {
                if (j <= 0) {
                    future = scheduledExecutorService.submit(bVar);
                } else {
                    future = scheduledExecutorService.schedule(bVar, j, timeUnit);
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
                scheduledDirectPeriodicTask.setFuture(this.f20733c.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                RxJavaPlugins.m586b(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }
}
