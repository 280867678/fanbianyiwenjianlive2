package tencent.p207fs;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.CompositeDisposable;
import tencent.p640tr.Disposable;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.fs.j */
/* loaded from: classes.dex */
public final class SingleScheduler extends AbstractC5237j {

    /* renamed from: b */
    public static final RxThreadFactory f9447b = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* renamed from: c */
    public static final ScheduledExecutorService f9448c;

    /* renamed from: a */
    public final AtomicReference<ScheduledExecutorService> f9449a;

    /* compiled from: SingleScheduler.java */
    /* renamed from: tencent.fs.j$a */
    /* loaded from: classes.dex */
    public static final class C2058a extends AbstractC5237j.AbstractC5239b {

        /* renamed from: a */
        public final ScheduledExecutorService f9450a;

        /* renamed from: b */
        public final CompositeDisposable f9451b = new CompositeDisposable();

        /* renamed from: c */
        public volatile boolean f9452c;

        public C2058a(ScheduledExecutorService scheduledExecutorService) {
            this.f9450a = scheduledExecutorService;
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: c */
        public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> future;
            EmptyDisposable cVar = EmptyDisposable.INSTANCE;
            if (this.f9452c) {
                return cVar;
            }
            Objects.requireNonNull(runnable, "run is null");
            ScheduledRunnable hVar = new ScheduledRunnable(runnable, this.f9451b);
            this.f9451b.mo1729c(hVar);
            try {
                if (j <= 0) {
                    future = this.f9450a.submit((Callable) hVar);
                } else {
                    future = this.f9450a.schedule((Callable) hVar, j, timeUnit);
                }
                hVar.m8532a(future);
                return hVar;
            } catch (RejectedExecutionException e) {
                mo21f();
                RxJavaPlugins.m7678m(e);
                return cVar;
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (!this.f9452c) {
                this.f9452c = true;
                this.f9451b.mo21f();
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f9452c;
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f9448c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public SingleScheduler() {
        RxThreadFactory fVar = f9447b;
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f9449a = atomicReference;
        atomicReference.lazySet(SchedulerPoolFactory.m8531a(fVar));
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new C2058a(this.f9449a.get());
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: c */
    public Disposable mo3434c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        Objects.requireNonNull(runnable, "run is null");
        ScheduledDirectTask gVar = new ScheduledDirectTask(runnable);
        try {
            if (j <= 0) {
                future = this.f9449a.get().submit(gVar);
            } else {
                future = this.f9449a.get().schedule(gVar, j, timeUnit);
            }
            gVar.m8535a(future);
            return gVar;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m7678m(e);
            return EmptyDisposable.INSTANCE;
        }
    }
}
