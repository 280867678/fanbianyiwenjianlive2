package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.p484b0.p485a.ListCompositeDisposable;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.g.a */
/* loaded from: classes2.dex */
public final class ComputationScheduler extends AbstractC6211s implements SchedulerMultiWorkerSupport {

    /* renamed from: c */
    public final ThreadFactory f20687c;

    /* renamed from: d */
    public final AtomicReference<C6188b> f20688d;

    /* renamed from: g */
    public static final int f20685g = m670a(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: h */
    public static final C6189c f20686h = new C6189c(new RxThreadFactory("RxComputationShutdown"));

    /* renamed from: f */
    public static final RxThreadFactory f20684f = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);

    /* renamed from: e */
    public static final C6188b f20683e = new C6188b(0, f20684f);

    /* compiled from: ComputationScheduler.java */
    /* renamed from: f.a.b0.g.a$b */
    /* loaded from: classes2.dex */
    public static final class C6188b implements SchedulerMultiWorkerSupport {

        /* renamed from: a */
        public final int f20694a;

        /* renamed from: b */
        public final C6189c[] f20695b;

        /* renamed from: c */
        public long f20696c;

        public C6188b(int i, ThreadFactory threadFactory) {
            this.f20694a = i;
            this.f20695b = new C6189c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f20695b[i2] = new C6189c(threadFactory);
            }
        }

        /* renamed from: a */
        public C6189c m668a() {
            int i = this.f20694a;
            if (i == 0) {
                return ComputationScheduler.f20686h;
            }
            C6189c[] cVarArr = this.f20695b;
            long j = this.f20696c;
            this.f20696c = 1 + j;
            return cVarArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void m667b() {
            for (C6189c cVar : this.f20695b) {
                cVar.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: f.a.b0.g.a$c */
    /* loaded from: classes2.dex */
    public static final class C6189c extends NewThreadWorker {
        public C6189c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        f20686h.dispose();
        f20683e.m667b();
    }

    public ComputationScheduler() {
        this(f20684f);
    }

    /* renamed from: a */
    public static int m670a(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new C6187a(this.f20688d.get().m668a());
    }

    /* renamed from: b */
    public void m669b() {
        C6188b bVar = new C6188b(f20685g, this.f20687c);
        if (!this.f20688d.compareAndSet(f20683e, bVar)) {
            bVar.m667b();
        }
    }

    public ComputationScheduler(ThreadFactory threadFactory) {
        this.f20687c = threadFactory;
        this.f20688d = new AtomicReference<>(f20683e);
        m669b();
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo451a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f20688d.get().m668a().m653b(runnable, j, timeUnit);
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: f.a.b0.g.a$a */
    /* loaded from: classes2.dex */
    public static final class C6187a extends AbstractC6211s.AbstractC6214c {

        /* renamed from: b */
        public final ListCompositeDisposable f20689b = new ListCompositeDisposable();

        /* renamed from: c */
        public final CompositeDisposable f20690c = new CompositeDisposable();

        /* renamed from: d */
        public final ListCompositeDisposable f20691d = new ListCompositeDisposable();

        /* renamed from: e */
        public final C6189c f20692e;

        /* renamed from: f */
        public volatile boolean f20693f;

        public C6187a(C6189c cVar) {
            this.f20692e = cVar;
            this.f20691d.mo446b(this.f20689b);
            this.f20691d.mo446b(this.f20690c);
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo464a(Runnable runnable) {
            if (this.f20693f) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f20692e.m655a(runnable, 0L, TimeUnit.MILLISECONDS, this.f20689b);
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (!this.f20693f) {
                this.f20693f = true;
                this.f20691d.dispose();
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20693f;
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f20693f) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f20692e.m655a(runnable, j, timeUnit, this.f20690c);
        }
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo466a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f20688d.get().m668a().m654b(runnable, j, j2, timeUnit);
    }
}
