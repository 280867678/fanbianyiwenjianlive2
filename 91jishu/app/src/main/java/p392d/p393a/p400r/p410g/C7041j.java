package p392d.p393a.p400r.p410g;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p397o.C6927a;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.g.j */
/* loaded from: classes2.dex */
public final class C7041j extends AbstractC6915k {

    /* renamed from: b */
    static final ThreadFactoryC7034f f28982b = new ThreadFactoryC7034f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* renamed from: c */
    static final ScheduledExecutorService f28983c;

    /* renamed from: d */
    final ThreadFactory f28984d;

    /* renamed from: e */
    final AtomicReference<ScheduledExecutorService> f28985e;

    /* renamed from: d.a.r.g.j$a */
    /* loaded from: classes2.dex */
    static final class C7042a extends AbstractC6915k.AbstractC6917b {

        /* renamed from: a */
        final ScheduledExecutorService f28986a;

        /* renamed from: b */
        final C6927a f28987b = new C6927a();

        /* renamed from: c */
        volatile boolean f28988c;

        C7042a(ScheduledExecutorService scheduledExecutorService) {
            this.f28986a = scheduledExecutorService;
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: c */
        public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f28988c) {
                return EnumC6950c.INSTANCE;
            }
            RunnableC7037h runnableC7037h = new RunnableC7037h(C7061a.m2272r(runnable), this.f28987b);
            this.f28987b.mo2411b(runnableC7037h);
            try {
                runnableC7037h.m2326a(j <= 0 ? this.f28986a.submit((Callable) runnableC7037h) : this.f28986a.schedule((Callable) runnableC7037h, j, timeUnit));
                return runnableC7037h;
            } catch (RejectedExecutionException e) {
                dispose();
                C7061a.m2274p(e);
                return EnumC6950c.INSTANCE;
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (!this.f28988c) {
                this.f28988c = true;
                this.f28987b.dispose();
            }
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f28983c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public C7041j() {
        this(f28982b);
    }

    public C7041j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f28985e = atomicReference;
        this.f28984d = threadFactory;
        atomicReference.lazySet(m2318d(threadFactory));
    }

    /* renamed from: d */
    static ScheduledExecutorService m2318d(ThreadFactory threadFactory) {
        return C7038i.m2325a(threadFactory);
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C7042a(this.f28985e.get());
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: c */
    public AbstractC6928b mo2315c(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7036g callableC7036g = new CallableC7036g(C7061a.m2272r(runnable));
        try {
            callableC7036g.m2343a(j <= 0 ? this.f28985e.get().submit(callableC7036g) : this.f28985e.get().schedule(callableC7036g, j, timeUnit));
            return callableC7036g;
        } catch (RejectedExecutionException e) {
            C7061a.m2274p(e);
            return EnumC6950c.INSTANCE;
        }
    }
}
