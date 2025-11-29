package p393d.p394a.p401r.p411g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p398o.C6900a;
import p393d.p394a.p401r.p402a.C6924d;
import p393d.p394a.p401r.p402a.EnumC6923c;

/* renamed from: d.a.r.g.b */
/* loaded from: classes2.dex */
public final class C6997b extends AbstractC6888k {

    /* renamed from: b */
    static final C6999b f26084b;

    /* renamed from: c */
    static final ThreadFactoryC7007f f26085c;

    /* renamed from: d */
    static final int f26086d = m30098d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: e */
    static final C7000c f26087e;

    /* renamed from: f */
    final ThreadFactory f26088f;

    /* renamed from: g */
    final AtomicReference<C6999b> f26089g;

    /* renamed from: d.a.r.g.b$a */
    /* loaded from: classes2.dex */
    static final class C6998a extends AbstractC6888k.AbstractC6890b {

        /* renamed from: a */
        private final C6924d f26090a;

        /* renamed from: b */
        private final C6900a f26091b;

        /* renamed from: c */
        private final C6924d f26092c;

        /* renamed from: d */
        private final C7000c f26093d;

        /* renamed from: e */
        volatile boolean f26094e;

        C6998a(C7000c c7000c) {
            this.f26093d = c7000c;
            C6924d c6924d = new C6924d();
            this.f26090a = c6924d;
            C6900a c6900a = new C6900a();
            this.f26091b = c6900a;
            C6924d c6924d2 = new C6924d();
            this.f26092c = c6924d2;
            c6924d2.mo24628b(c6924d);
            c6924d2.mo24628b(c6900a);
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: b */
        public AbstractC6901b mo24620b(Runnable runnable) {
            return this.f26094e ? EnumC6923c.INSTANCE : this.f26093d.mo24720d(runnable, 0L, TimeUnit.MILLISECONDS, this.f26090a);
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: c */
        public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f26094e ? EnumC6923c.INSTANCE : this.f26093d.mo24720d(runnable, j, timeUnit, this.f26091b);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (!this.f26094e) {
                this.f26094e = true;
                this.f26092c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$b */
    /* loaded from: classes2.dex */
    public static final class C6999b {

        /* renamed from: a */
        final int f26095a;

        /* renamed from: b */
        final C7000c[] f26096b;

        /* renamed from: c */
        long f26097c;

        C6999b(int i, ThreadFactory threadFactory) {
            this.f26095a = i;
            this.f26096b = new C7000c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f26096b[i2] = new C7000c(threadFactory);
            }
        }

        /* renamed from: a */
        public C7000c mo24709a() {
            int i = this.f26095a;
            if (i == 0) {
                return C6997b.f26087e;
            }
            C7000c[] c7000cArr = this.f26096b;
            long j = this.f26097c;
            this.f26097c = 1 + j;
            return c7000cArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void mo24710b() {
            for (C7000c c7000c : this.f26096b) {
                c7000c.dispose();
            }
        }
    }

    /* renamed from: d.a.r.g.b$c */
    /* loaded from: classes2.dex */
    public static final class C7000c extends C7006e {
        C7000c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        C7000c c7000c = new C7000c(new ThreadFactoryC7007f("RxComputationShutdown"));
        f26087e = c7000c;
        c7000c.dispose();
        ThreadFactoryC7007f threadFactoryC7007f = new ThreadFactoryC7007f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f26085c = threadFactoryC7007f;
        C6999b c6999b = new C6999b(0, threadFactoryC7007f);
        f26084b = c6999b;
        c6999b.mo24710b();
    }

    public C6997b() {
        this(f26085c);
    }

    public C6997b(ThreadFactory threadFactory) {
        this.f26088f = threadFactory;
        this.f26089g = new AtomicReference<>(f26084b);
        mo24708e();
    }

    /* renamed from: d */
    static int m30098d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C6998a(this.f26089g.get().mo24709a());
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: c */
    public AbstractC6901b mo24616c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f26089g.get().mo24709a().mo24721e(runnable, j, timeUnit);
    }

    /* renamed from: e */
    public void mo24708e() {
        C6999b c6999b = new C6999b(f26086d, this.f26088f);
        if (!this.f26089g.compareAndSet(f26084b, c6999b)) {
            c6999b.mo24710b();
        }
    }
}
