package f.a.b0.g;

import f.a.e0.a;
import f.a.s;
import f.a.y.b;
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

/* compiled from: NewThreadWorker.java */
/* loaded from: classes2.dex */
public class e extends s.c implements b {

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f14456b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f14457c;

    public e(ThreadFactory threadFactory) {
        this.f14456b = h.a(threadFactory);
    }

    @Override // f.a.s.c
    public b a(Runnable runnable) {
        return a(runnable, 0L, null);
    }

    public b b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(a.a(runnable));
        try {
            if (j <= 0) {
                future = this.f14456b.submit(scheduledDirectTask);
            } else {
                future = this.f14456b.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(future);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            a.b(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // f.a.y.b
    public void dispose() {
        if (!this.f14457c) {
            this.f14457c = true;
            this.f14456b.shutdownNow();
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14457c;
    }

    @Override // f.a.s.c
    public b a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.f14457c) {
            return EmptyDisposable.INSTANCE;
        }
        return a(runnable, j, timeUnit, (f.a.b0.a.a) null);
    }

    public ScheduledRunnable a(Runnable runnable, long j, TimeUnit timeUnit, f.a.b0.a.a aVar) {
        Future<?> future;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(a.a(runnable), aVar);
        if (aVar != null && !aVar.b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                future = this.f14456b.submit((Callable) scheduledRunnable);
            } else {
                future = this.f14456b.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.setFuture(future);
        } catch (RejectedExecutionException e2) {
            if (aVar != null) {
                aVar.a(scheduledRunnable);
            }
            a.b(e2);
        }
        return scheduledRunnable;
    }

    public b b(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> future;
        Runnable a2 = a.a(runnable);
        if (j2 <= 0) {
            b bVar = new b(a2, this.f14456b);
            try {
                if (j <= 0) {
                    future = this.f14456b.submit(bVar);
                } else {
                    future = this.f14456b.schedule(bVar, j, timeUnit);
                }
                bVar.a(future);
                return bVar;
            } catch (RejectedExecutionException e2) {
                a.b(e2);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(a2);
            try {
                scheduledDirectPeriodicTask.setFuture(this.f14456b.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e3) {
                a.b(e3);
                return EmptyDisposable.INSTANCE;
            }
        }
    }

    public void a() {
        if (!this.f14457c) {
            this.f14457c = true;
            this.f14456b.shutdown();
        }
    }
}
