package p393d.p394a.p401r.p411g;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p398o.C6900a;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.g.j */
/* loaded from: classes2.dex */
public final class C7014j extends AbstractC6888k {

    /* renamed from: b */
    static final ThreadFactoryC7007f f26133b = new ThreadFactoryC7007f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* renamed from: c */
    static final ScheduledExecutorService f26134c;

    /* renamed from: d */
    final ThreadFactory f26135d;

    /* renamed from: e */
    final AtomicReference<ScheduledExecutorService> f26136e;

    /* renamed from: d.a.r.g.j$a */
    /* loaded from: classes2.dex */
    static final class C7015a extends AbstractC6888k.AbstractC6890b {

        /* renamed from: a */
        final ScheduledExecutorService f26137a;

        /* renamed from: b */
        final C6900a f26138b = new C6900a();

        /* renamed from: c */
        volatile boolean f26139c;

        C7015a(ScheduledExecutorService scheduledExecutorService) {
            this.f26137a = scheduledExecutorService;
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: c */
        public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f26139c) {
                return EnumC6923c.INSTANCE;
            }
            RunnableC7010h runnableC7010h = new RunnableC7010h(C7034a.m30181r(runnable), this.f26138b);
            this.f26138b.mo24628b(runnableC7010h);
            try {
                runnableC7010h.mo24727a(j <= 0 ? this.f26137a.submit((Callable) runnableC7010h) : this.f26137a.schedule((Callable) runnableC7010h, j, timeUnit));
                return runnableC7010h;
            } catch (RejectedExecutionException e) {
                dispose();
                C7034a.m30179p(e);
                return EnumC6923c.INSTANCE;
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (!this.f26139c) {
                this.f26139c = true;
                this.f26138b.dispose();
            }
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f26134c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public C7014j() {
        this(f26133b);
    }

    public C7014j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f26136e = atomicReference;
        this.f26135d = threadFactory;
        atomicReference.lazySet(m30131d(threadFactory));
    }

    /* renamed from: d */
    static ScheduledExecutorService m30131d(ThreadFactory threadFactory) {
        return C7011i.m30124a(threadFactory);
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C7015a(this.f26136e.get());
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: c */
    public AbstractC6901b mo24616c(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7009g callableC7009g = new CallableC7009g(C7034a.m30181r(runnable));
        try {
            callableC7009g.mo24707a(j <= 0 ? this.f26136e.get().submit(callableC7009g) : this.f26136e.get().schedule(callableC7009g, j, timeUnit));
            return callableC7009g;
        } catch (RejectedExecutionException e) {
            C7034a.m30179p(e);
            return EnumC6923c.INSTANCE;
        }
    }
}
