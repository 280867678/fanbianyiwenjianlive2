package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.schedulers.k */
/* loaded from: classes3.dex */
public final class C18499k extends AbstractC17743ah {

    /* renamed from: b */
    final ThreadFactory f58888b;

    /* renamed from: c */
    final AtomicReference<ScheduledExecutorService> f58889c;

    /* renamed from: e */
    static final ScheduledExecutorService f58885e = Executors.newScheduledThreadPool(0);

    /* renamed from: g */
    private static final String f58887g = "RxSingleScheduler";

    /* renamed from: f */
    private static final String f58886f = "rx2.single-priority";

    /* renamed from: d */
    static final RxThreadFactory f58884d = new RxThreadFactory(f58887g, Math.max(1, Math.min(10, Integer.getInteger(f58886f, 5).intValue())), true);

    static {
        f58885e.shutdown();
    }

    public C18499k() {
        this(f58884d);
    }

    public C18499k(ThreadFactory threadFactory) {
        this.f58889c = new AtomicReference<>();
        this.f58888b = threadFactory;
        this.f58889c.lazySet(m16613a(threadFactory));
    }

    /* renamed from: a */
    static ScheduledExecutorService m16613a(ThreadFactory threadFactory) {
        return C18496j.m16619a(threadFactory);
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: c */
    public void mo16612c() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = null;
        do {
            scheduledExecutorService = this.f58889c.get();
            if (scheduledExecutorService != f58885e) {
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorService2 == null) {
                scheduledExecutorService2 = m16613a(this.f58888b);
            }
        } while (!this.f58889c.compareAndSet(scheduledExecutorService, scheduledExecutorService2));
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: d */
    public void mo16611d() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.f58889c.get();
        ScheduledExecutorService scheduledExecutorService2 = f58885e;
        if (scheduledExecutorService != scheduledExecutorService2 && (andSet = this.f58889c.getAndSet(scheduledExecutorService2)) != f58885e) {
            andSet.shutdownNow();
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C18500a(this.f58889c.get());
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(C17793a.m17091a(runnable));
        try {
            if (j <= 0) {
                future = this.f58889c.get().submit(scheduledDirectTask);
            } else {
                future = this.f58889c.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            C17793a.m17090a(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16614a(@AbstractC17758e Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a = C17793a.m17091a(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f58889c.get();
            CallableC18486d dVar = new CallableC18486d(a, scheduledExecutorService);
            try {
                if (j <= 0) {
                    future = scheduledExecutorService.submit(dVar);
                } else {
                    future = scheduledExecutorService.schedule(dVar, j, timeUnit);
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
                scheduledDirectPeriodicTask.setFuture(this.f58889c.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e2) {
                C17793a.m17090a(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.k$a */
    /* loaded from: classes3.dex */
    static final class C18500a extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        final ScheduledExecutorService f58890a;

        /* renamed from: b */
        final C17788a f58891b = new C17788a();

        /* renamed from: c */
        volatile boolean f58892c;

        C18500a(ScheduledExecutorService scheduledExecutorService) {
            this.f58890a = scheduledExecutorService;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            Future<?> future;
            if (this.f58892c) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(C17793a.m17091a(runnable), this.f58891b);
            this.f58891b.mo16997a(scheduledRunnable);
            try {
                if (j <= 0) {
                    future = this.f58890a.submit((Callable) scheduledRunnable);
                } else {
                    future = this.f58890a.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.setFuture(future);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                C17793a.m17090a(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f58892c) {
                this.f58892c = true;
                this.f58891b.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58892c;
        }
    }
}
