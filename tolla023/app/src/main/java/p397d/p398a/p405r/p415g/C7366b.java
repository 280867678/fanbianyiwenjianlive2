package p397d.p398a.p405r.p415g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p402o.C7269a;
import p397d.p398a.p405r.p406a.C7293d;
import p397d.p398a.p405r.p406a.EnumC7292c;

/* renamed from: d.a.r.g.b */
/* loaded from: classes2.dex */
public final class C7366b extends AbstractC7257k {

    /* renamed from: b */
    static final C7368b f29691b;

    /* renamed from: c */
    static final ThreadFactoryC7376f f29692c;

    /* renamed from: d */
    static final int f29693d = m2471d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: e */
    static final C7369c f29694e;

    /* renamed from: f */
    final ThreadFactory f29695f;

    /* renamed from: g */
    final AtomicReference<C7368b> f29696g;

    /* renamed from: d.a.r.g.b$a */
    /* loaded from: classes2.dex */
    static final class C7367a extends AbstractC7257k.AbstractC7259b {

        /* renamed from: a */
        private final C7293d f29697a;

        /* renamed from: b */
        private final C7269a f29698b;

        /* renamed from: c */
        private final C7293d f29699c;

        /* renamed from: d */
        private final C7369c f29700d;

        /* renamed from: e */
        volatile boolean f29701e;

        C7367a(C7369c c7369c) {
            this.f29700d = c7369c;
            C7293d c7293d = new C7293d();
            this.f29697a = c7293d;
            C7269a c7269a = new C7269a();
            this.f29698b = c7269a;
            C7293d c7293d2 = new C7293d();
            this.f29699c = c7293d2;
            c7293d2.mo2540b(c7293d);
            c7293d2.mo2540b(c7269a);
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: b */
        public AbstractC7270b mo2441b(Runnable runnable) {
            return this.f29701e ? EnumC7292c.INSTANCE : this.f29700d.m2459d(runnable, 0L, TimeUnit.MILLISECONDS, this.f29697a);
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: c */
        public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f29701e ? EnumC7292c.INSTANCE : this.f29700d.m2459d(runnable, j, timeUnit, this.f29698b);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (!this.f29701e) {
                this.f29701e = true;
                this.f29699c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$b */
    /* loaded from: classes2.dex */
    public static final class C7368b {

        /* renamed from: a */
        final int f29702a;

        /* renamed from: b */
        final C7369c[] f29703b;

        /* renamed from: c */
        long f29704c;

        C7368b(int i, ThreadFactory threadFactory) {
            this.f29702a = i;
            this.f29703b = new C7369c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f29703b[i2] = new C7369c(threadFactory);
            }
        }

        /* renamed from: a */
        public C7369c m2469a() {
            int i = this.f29702a;
            if (i == 0) {
                return C7366b.f29694e;
            }
            C7369c[] c7369cArr = this.f29703b;
            long j = this.f29704c;
            this.f29704c = 1 + j;
            return c7369cArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void m2468b() {
            for (C7369c c7369c : this.f29703b) {
                c7369c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$c */
    /* loaded from: classes2.dex */
    public static final class C7369c extends C7375e {
        C7369c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        C7369c c7369c = new C7369c(new ThreadFactoryC7376f("RxComputationShutdown"));
        f29694e = c7369c;
        c7369c.dispose();
        ThreadFactoryC7376f threadFactoryC7376f = new ThreadFactoryC7376f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f29692c = threadFactoryC7376f;
        C7368b c7368b = new C7368b(0, threadFactoryC7376f);
        f29691b = c7368b;
        c7368b.m2468b();
    }

    public C7366b() {
        this(f29692c);
    }

    public C7366b(ThreadFactory threadFactory) {
        this.f29695f = threadFactory;
        this.f29696g = new AtomicReference<>(f29691b);
        m2470e();
    }

    /* renamed from: d */
    static int m2471d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7367a(this.f29696g.get().m2469a());
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: c */
    public AbstractC7270b mo2444c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f29696g.get().m2469a().m2458e(runnable, j, timeUnit);
    }

    /* renamed from: e */
    public void m2470e() {
        C7368b c7368b = new C7368b(f29693d, this.f29695f);
        if (!this.f29696g.compareAndSet(f29691b, c7368b)) {
            c7368b.m2468b();
        }
    }
}
