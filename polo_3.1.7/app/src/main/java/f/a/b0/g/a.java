package f.a.b0.g;

import f.a.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ComputationScheduler.java */
/* loaded from: classes2.dex */
public final class a extends s implements g {

    /* renamed from: c  reason: collision with root package name */
    public final ThreadFactory f14420c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference<b> f14421d;

    /* renamed from: g  reason: collision with root package name */
    public static final int f14418g = a(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: h  reason: collision with root package name */
    public static final c f14419h = new c(new RxThreadFactory("RxComputationShutdown"));

    /* renamed from: f  reason: collision with root package name */
    public static final RxThreadFactory f14417f = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);

    /* renamed from: e  reason: collision with root package name */
    public static final b f14416e = new b(0, f14417f);

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements g {

        /* renamed from: a  reason: collision with root package name */
        public final int f14427a;

        /* renamed from: b  reason: collision with root package name */
        public final c[] f14428b;

        /* renamed from: c  reason: collision with root package name */
        public long f14429c;

        public b(int i2, ThreadFactory threadFactory) {
            this.f14427a = i2;
            this.f14428b = new c[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                this.f14428b[i3] = new c(threadFactory);
            }
        }

        public c a() {
            int i2 = this.f14427a;
            if (i2 == 0) {
                return a.f14419h;
            }
            c[] cVarArr = this.f14428b;
            long j = this.f14429c;
            this.f14429c = 1 + j;
            return cVarArr[(int) (j % i2)];
        }

        public void b() {
            for (c cVar : this.f14428b) {
                cVar.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends e {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        f14419h.dispose();
        f14416e.b();
    }

    public a() {
        this(f14417f);
    }

    public static int a(int i2, int i3) {
        return (i3 <= 0 || i3 > i2) ? i2 : i3;
    }

    @Override // f.a.s
    public s.c a() {
        return new C0175a(this.f14421d.get().a());
    }

    public void b() {
        b bVar = new b(f14418g, this.f14420c);
        if (!this.f14421d.compareAndSet(f14416e, bVar)) {
            bVar.b();
        }
    }

    public a(ThreadFactory threadFactory) {
        this.f14420c = threadFactory;
        this.f14421d = new AtomicReference<>(f14416e);
        b();
    }

    @Override // f.a.s
    public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f14421d.get().a().b(runnable, j, timeUnit);
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: f.a.b0.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0175a extends s.c {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.b0.a.b f14422b = new f.a.b0.a.b();

        /* renamed from: c  reason: collision with root package name */
        public final f.a.y.a f14423c = new f.a.y.a();

        /* renamed from: d  reason: collision with root package name */
        public final f.a.b0.a.b f14424d = new f.a.b0.a.b();

        /* renamed from: e  reason: collision with root package name */
        public final c f14425e;

        /* renamed from: f  reason: collision with root package name */
        public volatile boolean f14426f;

        public C0175a(c cVar) {
            this.f14425e = cVar;
            this.f14424d.b(this.f14422b);
            this.f14424d.b(this.f14423c);
        }

        @Override // f.a.s.c
        public f.a.y.b a(Runnable runnable) {
            if (this.f14426f) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f14425e.a(runnable, 0L, TimeUnit.MILLISECONDS, this.f14422b);
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.f14426f) {
                this.f14426f = true;
                this.f14424d.dispose();
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14426f;
        }

        @Override // f.a.s.c
        public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f14426f) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f14425e.a(runnable, j, timeUnit, this.f14423c);
        }
    }

    @Override // f.a.s
    public f.a.y.b a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f14421d.get().a().b(runnable, j, j2, timeUnit);
    }
}
