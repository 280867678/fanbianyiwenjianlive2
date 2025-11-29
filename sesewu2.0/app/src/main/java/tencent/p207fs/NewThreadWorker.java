package tencent.p207fs;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableContainer;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.fs.e */
/* loaded from: classes.dex */
public class NewThreadWorker extends AbstractC5237j.AbstractC5239b implements Disposable {

    /* renamed from: a */
    public final ScheduledExecutorService f9437a;

    /* renamed from: b */
    public volatile boolean f9438b;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.f9437a = SchedulerPoolFactory.m8531a(threadFactory);
    }

    @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
    /* renamed from: b */
    public Disposable mo3714b(Runnable runnable) {
        return mo3433c(runnable, 0L, null);
    }

    @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
    /* renamed from: c */
    public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.f9438b) {
            return EmptyDisposable.INSTANCE;
        }
        return m8533d(runnable, j, timeUnit, null);
    }

    /* renamed from: d */
    public ScheduledRunnable m8533d(Runnable runnable, long j, TimeUnit timeUnit, DisposableContainer aVar) {
        Future<?> future;
        Objects.requireNonNull(runnable, "run is null");
        ScheduledRunnable hVar = new ScheduledRunnable(runnable, aVar);
        if (aVar != null && !aVar.mo1729c(hVar)) {
            return hVar;
        }
        try {
            if (j <= 0) {
                future = this.f9437a.submit((Callable) hVar);
            } else {
                future = this.f9437a.schedule((Callable) hVar, j, timeUnit);
            }
            hVar.m8532a(future);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.mo1730b(hVar);
            }
            RxJavaPlugins.m7678m(e);
        }
        return hVar;
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        if (!this.f9438b) {
            this.f9438b = true;
            this.f9437a.shutdownNow();
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return this.f9438b;
    }
}
