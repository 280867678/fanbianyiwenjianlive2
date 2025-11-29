package p392d.p393a.p400r.p410g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p397o.C6927a;
import p392d.p393a.p400r.p401a.C6951d;
import p392d.p393a.p400r.p401a.EnumC6950c;

/* renamed from: d.a.r.g.b */
/* loaded from: classes2.dex */
public final class C7024b extends AbstractC6915k {

    /* renamed from: b */
    static final C7026b f28933b;

    /* renamed from: c */
    static final ThreadFactoryC7034f f28934c;

    /* renamed from: d */
    static final int f28935d = m2342d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: e */
    static final C7027c f28936e;

    /* renamed from: f */
    final ThreadFactory f28937f;

    /* renamed from: g */
    final AtomicReference<C7026b> f28938g;

    /* renamed from: d.a.r.g.b$a */
    /* loaded from: classes2.dex */
    static final class C7025a extends AbstractC6915k.AbstractC6917b {

        /* renamed from: a */
        private final C6951d f28939a;

        /* renamed from: b */
        private final C6927a f28940b;

        /* renamed from: c */
        private final C6951d f28941c;

        /* renamed from: d */
        private final C7027c f28942d;

        /* renamed from: e */
        volatile boolean f28943e;

        C7025a(C7027c c7027c) {
            this.f28942d = c7027c;
            C6951d c6951d = new C6951d();
            this.f28939a = c6951d;
            C6927a c6927a = new C6927a();
            this.f28940b = c6927a;
            C6951d c6951d2 = new C6951d();
            this.f28941c = c6951d2;
            c6951d2.mo2411b(c6951d);
            c6951d2.mo2411b(c6927a);
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: b */
        public AbstractC6928b mo2312b(Runnable runnable) {
            return this.f28943e ? EnumC6950c.INSTANCE : this.f28942d.m2330d(runnable, 0L, TimeUnit.MILLISECONDS, this.f28939a);
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: c */
        public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f28943e ? EnumC6950c.INSTANCE : this.f28942d.m2330d(runnable, j, timeUnit, this.f28940b);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (!this.f28943e) {
                this.f28943e = true;
                this.f28941c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$b */
    /* loaded from: classes2.dex */
    public static final class C7026b {

        /* renamed from: a */
        final int f28944a;

        /* renamed from: b */
        final C7027c[] f28945b;

        /* renamed from: c */
        long f28946c;

        C7026b(int i, ThreadFactory threadFactory) {
            this.f28944a = i;
            this.f28945b = new C7027c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f28945b[i2] = new C7027c(threadFactory);
            }
        }

        /* renamed from: a */
        public C7027c m2340a() {
            int i = this.f28944a;
            if (i == 0) {
                return C7024b.f28936e;
            }
            C7027c[] c7027cArr = this.f28945b;
            long j = this.f28946c;
            this.f28946c = 1 + j;
            return c7027cArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void m2339b() {
            for (C7027c c7027c : this.f28945b) {
                c7027c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$c */
    /* loaded from: classes2.dex */
    public static final class C7027c extends C7033e {
        C7027c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        C7027c c7027c = new C7027c(new ThreadFactoryC7034f("RxComputationShutdown"));
        f28936e = c7027c;
        c7027c.dispose();
        ThreadFactoryC7034f threadFactoryC7034f = new ThreadFactoryC7034f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f28934c = threadFactoryC7034f;
        C7026b c7026b = new C7026b(0, threadFactoryC7034f);
        f28933b = c7026b;
        c7026b.m2339b();
    }

    public C7024b() {
        this(f28934c);
    }

    public C7024b(ThreadFactory threadFactory) {
        this.f28937f = threadFactory;
        this.f28938g = new AtomicReference<>(f28933b);
        m2341e();
    }

    /* renamed from: d */
    static int m2342d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C7025a(this.f28938g.get().m2340a());
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: c */
    public AbstractC6928b mo2315c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f28938g.get().m2340a().m2329e(runnable, j, timeUnit);
    }

    /* renamed from: e */
    public void m2341e() {
        C7026b c7026b = new C7026b(f28935d, this.f28937f);
        if (!this.f28938g.compareAndSet(f28933b, c7026b)) {
            c7026b.m2339b();
        }
    }
}
