package f.a.b0.g;

import f.a.s;
import f.a.y.b;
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

/* compiled from: SingleScheduler.java */
/* loaded from: classes2.dex */
public final class i extends s {

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f14464c;

    /* renamed from: e  reason: collision with root package name */
    public static final ScheduledExecutorService f14463e = Executors.newScheduledThreadPool(0);

    /* renamed from: d  reason: collision with root package name */
    public static final RxThreadFactory f14462d = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* compiled from: SingleScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends s.c {

        /* renamed from: b  reason: collision with root package name */
        public final ScheduledExecutorService f14465b;

        /* renamed from: c  reason: collision with root package name */
        public final f.a.y.a f14466c = new f.a.y.a();

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14467d;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f14465b = scheduledExecutorService;
        }

        @Override // f.a.s.c
        public b a(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> future;
            if (this.f14467d) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(f.a.e0.a.a(runnable), this.f14466c);
            this.f14466c.b(scheduledRunnable);
            try {
                if (j <= 0) {
                    future = this.f14465b.submit((Callable) scheduledRunnable);
                } else {
                    future = this.f14465b.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.setFuture(future);
                return scheduledRunnable;
            } catch (RejectedExecutionException e2) {
                dispose();
                f.a.e0.a.b(e2);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.f14467d) {
                this.f14467d = true;
                this.f14466c.dispose();
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14467d;
        }
    }

    static {
        f14463e.shutdown();
    }

    public i() {
        this(f14462d);
    }

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        return h.a(threadFactory);
    }

    public i(ThreadFactory threadFactory) {
        this.f14464c = new AtomicReference<>();
        this.f14464c.lazySet(a(threadFactory));
    }

    @Override // f.a.s
    public s.c a() {
        return new a(this.f14464c.get());
    }

    @Override // f.a.s
    public b a(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(f.a.e0.a.a(runnable));
        try {
            if (j <= 0) {
                future = this.f14464c.get().submit(scheduledDirectTask);
            } else {
                future = this.f14464c.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            f.a.e0.a.b(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // f.a.s
    public b a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a2 = f.a.e0.a.a(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f14464c.get();
            b bVar = new b(a2, scheduledExecutorService);
            try {
                if (j <= 0) {
                    future = scheduledExecutorService.submit(bVar);
                } else {
                    future = scheduledExecutorService.schedule(bVar, j, timeUnit);
                }
                bVar.a(future);
                return bVar;
            } catch (RejectedExecutionException e2) {
                f.a.e0.a.b(e2);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(a2);
            try {
                scheduledDirectPeriodicTask.setFuture(this.f14464c.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e3) {
                f.a.e0.a.b(e3);
                return EmptyDisposable.INSTANCE;
            }
        }
    }
}
