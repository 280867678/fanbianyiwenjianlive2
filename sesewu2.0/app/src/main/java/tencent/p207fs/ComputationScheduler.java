package tencent.p207fs;

import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.CompositeDisposable;
import tencent.p640tr.Disposable;
import tencent.p733wr.EmptyDisposable;
import tencent.p733wr.ListCompositeDisposable;

/* renamed from: tencent.fs.b */
/* loaded from: classes.dex */
public final class ComputationScheduler extends AbstractC5237j {

    /* renamed from: c */
    public static final C2051b f9402c;

    /* renamed from: d */
    public static final RxThreadFactory f9403d;

    /* renamed from: e */
    public static final int f9404e;

    /* renamed from: f */
    public static final C2052c f9405f;

    /* renamed from: a */
    public final ThreadFactory f9406a;

    /* renamed from: b */
    public final AtomicReference<C2051b> f9407b;

    /* compiled from: ComputationScheduler.java */
    /* renamed from: tencent.fs.b$a */
    /* loaded from: classes.dex */
    public static final class C2050a extends AbstractC5237j.AbstractC5239b {

        /* renamed from: a */
        public final ListCompositeDisposable f9408a;

        /* renamed from: b */
        public final CompositeDisposable f9409b;

        /* renamed from: c */
        public final ListCompositeDisposable f9410c;

        /* renamed from: d */
        public final C2052c f9411d;

        /* renamed from: e */
        public volatile boolean f9412e;

        public C2050a(C2052c cVar) {
            this.f9411d = cVar;
            ListCompositeDisposable dVar = new ListCompositeDisposable();
            this.f9408a = dVar;
            CompositeDisposable aVar = new CompositeDisposable();
            this.f9409b = aVar;
            ListCompositeDisposable dVar2 = new ListCompositeDisposable();
            this.f9410c = dVar2;
            dVar2.mo1729c(dVar);
            dVar2.mo1729c(aVar);
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: b */
        public Disposable mo3714b(Runnable runnable) {
            if (this.f9412e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f9411d.m8533d(runnable, 0L, TimeUnit.MILLISECONDS, this.f9408a);
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: c */
        public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f9412e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f9411d.m8533d(runnable, j, timeUnit, this.f9409b);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (!this.f9412e) {
                this.f9412e = true;
                this.f9410c.mo21f();
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f9412e;
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: tencent.fs.b$b */
    /* loaded from: classes.dex */
    public static final class C2051b {

        /* renamed from: a */
        public final int f9413a;

        /* renamed from: b */
        public final C2052c[] f9414b;

        /* renamed from: c */
        public long f9415c;

        public C2051b(int i, ThreadFactory threadFactory) {
            this.f9413a = i;
            this.f9414b = new C2052c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f9414b[i2] = new C2052c(threadFactory);
            }
        }

        /* renamed from: a */
        public C2052c m8534a() {
            int i = this.f9413a;
            if (i == 0) {
                return ComputationScheduler.f9405f;
            }
            C2052c[] cVarArr = this.f9414b;
            long j = this.f9415c;
            this.f9415c = 1 + j;
            return cVarArr[(int) (j % i)];
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: tencent.fs.b$c */
    /* loaded from: classes.dex */
    public static final class C2052c extends NewThreadWorker {
        public C2052c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f9404e = availableProcessors;
        C2052c cVar = new C2052c(new RxThreadFactory("RxComputationShutdown"));
        f9405f = cVar;
        cVar.mo21f();
        RxThreadFactory fVar = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f9403d = fVar;
        C2051b bVar = new C2051b(0, fVar);
        f9402c = bVar;
        for (C2052c cVar2 : bVar.f9414b) {
            cVar2.mo21f();
        }
    }

    public ComputationScheduler() {
        RxThreadFactory fVar = f9403d;
        this.f9406a = fVar;
        C2051b bVar = f9402c;
        AtomicReference<C2051b> atomicReference = new AtomicReference<>(bVar);
        this.f9407b = atomicReference;
        C2051b bVar2 = new C2051b(f9404e, fVar);
        if (!atomicReference.compareAndSet(bVar, bVar2)) {
            for (C2052c cVar : bVar2.f9414b) {
                cVar.mo21f();
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new C2050a(this.f9407b.get().m8534a());
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: c */
    public Disposable mo3434c(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> future;
        C2052c a = this.f9407b.get().m8534a();
        Objects.requireNonNull(a);
        Objects.requireNonNull(runnable, "run is null");
        ScheduledDirectTask gVar = new ScheduledDirectTask(runnable);
        try {
            if (j <= 0) {
                future = a.f9437a.submit(gVar);
            } else {
                future = a.f9437a.schedule(gVar, j, timeUnit);
            }
            gVar.m8535a(future);
            return gVar;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m7678m(e);
            return EmptyDisposable.INSTANCE;
        }
    }
}
