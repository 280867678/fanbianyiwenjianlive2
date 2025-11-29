package p397d.p398a.p405r.p415g;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p402o.C7269a;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.g.j */
/* loaded from: classes2.dex */
public final class C7383j extends AbstractC7257k {

    /* renamed from: b */
    static final ThreadFactoryC7376f f29740b = new ThreadFactoryC7376f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* renamed from: c */
    static final ScheduledExecutorService f29741c;

    /* renamed from: d */
    final ThreadFactory f29742d;

    /* renamed from: e */
    final AtomicReference<ScheduledExecutorService> f29743e;

    /* renamed from: d.a.r.g.j$a */
    /* loaded from: classes2.dex */
    static final class C7384a extends AbstractC7257k.AbstractC7259b {

        /* renamed from: a */
        final ScheduledExecutorService f29744a;

        /* renamed from: b */
        final C7269a f29745b = new C7269a();

        /* renamed from: c */
        volatile boolean f29746c;

        C7384a(ScheduledExecutorService scheduledExecutorService) {
            this.f29744a = scheduledExecutorService;
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: c */
        public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f29746c) {
                return EnumC7292c.INSTANCE;
            }
            RunnableC7379h runnableC7379h = new RunnableC7379h(C7403a.m2401r(runnable), this.f29745b);
            this.f29745b.mo2540b(runnableC7379h);
            try {
                runnableC7379h.m2455a(j <= 0 ? this.f29744a.submit((Callable) runnableC7379h) : this.f29744a.schedule((Callable) runnableC7379h, j, timeUnit));
                return runnableC7379h;
            } catch (RejectedExecutionException e) {
                dispose();
                C7403a.m2403p(e);
                return EnumC7292c.INSTANCE;
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (!this.f29746c) {
                this.f29746c = true;
                this.f29745b.dispose();
            }
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f29741c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public C7383j() {
        this(f29740b);
    }

    public C7383j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f29743e = atomicReference;
        this.f29742d = threadFactory;
        atomicReference.lazySet(m2447d(threadFactory));
    }

    /* renamed from: d */
    static ScheduledExecutorService m2447d(ThreadFactory threadFactory) {
        return C7380i.m2454a(threadFactory);
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7384a(this.f29743e.get());
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: c */
    public AbstractC7270b mo2444c(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7378g callableC7378g = new CallableC7378g(C7403a.m2401r(runnable));
        try {
            callableC7378g.m2472a(j <= 0 ? this.f29743e.get().submit(callableC7378g) : this.f29743e.get().schedule(callableC7378g, j, timeUnit));
            return callableC7378g;
        } catch (RejectedExecutionException e) {
            C7403a.m2403p(e);
            return EnumC7292c.INSTANCE;
        }
    }
}
