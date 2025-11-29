package p393d.p394a.p401r.p411g;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p398o.C6900a;
import p393d.p394a.p401r.p402a.EnumC6923c;

/* renamed from: d.a.r.g.c */
/* loaded from: classes2.dex */
public final class C7001c extends AbstractC6888k {

    /* renamed from: b */
    static final ThreadFactoryC7007f f26098b;

    /* renamed from: c */
    static final ThreadFactoryC7007f f26099c;

    /* renamed from: f */
    static final C7004c f26102f;

    /* renamed from: g */
    static final RunnableC7002a f26103g;

    /* renamed from: h */
    final ThreadFactory f26104h;

    /* renamed from: i */
    final AtomicReference<RunnableC7002a> f26105i;

    /* renamed from: e */
    private static final TimeUnit f26101e = TimeUnit.SECONDS;

    /* renamed from: d */
    private static final long f26100d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: d.a.r.g.c$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7002a implements Runnable {

        /* renamed from: a */
        private final long f26106a;

        /* renamed from: b */
        private final ConcurrentLinkedQueue<C7004c> f26107b;

        /* renamed from: c */
        final C6900a f26108c;

        /* renamed from: d */
        private final ScheduledExecutorService f26109d;

        /* renamed from: e */
        private final Future<?> f26110e;

        /* renamed from: f */
        private final ThreadFactory f26111f;

        RunnableC7002a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f26106a = nanos;
            this.f26107b = new ConcurrentLinkedQueue<>();
            this.f26108c = new C6900a();
            this.f26111f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, C7001c.f26099c);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f26109d = scheduledExecutorService;
            this.f26110e = scheduledFuture;
        }

        /* renamed from: a */
        void mo24712a() {
            if (!this.f26107b.isEmpty()) {
                long mo24714c = mo24714c();
                Iterator<C7004c> it = this.f26107b.iterator();
                while (it.hasNext()) {
                    C7004c next = it.next();
                    if (next.mo24718g() > mo24714c) {
                        return;
                    }
                    if (this.f26107b.remove(next)) {
                        this.f26108c.mo24627a(next);
                    }
                }
            }
        }

        /* renamed from: b */
        C7004c mo24713b() {
            if (this.f26108c.mo24631e()) {
                return C7001c.f26102f;
            }
            while (!this.f26107b.isEmpty()) {
                C7004c poll = this.f26107b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C7004c c7004c = new C7004c(this.f26111f);
            this.f26108c.mo24628b(c7004c);
            return c7004c;
        }

        /* renamed from: c */
        long mo24714c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        void mo24715d(C7004c c7004c) {
            c7004c.mo24719h(mo24714c() + this.f26106a);
            this.f26107b.offer(c7004c);
        }

        /* renamed from: e */
        void mo24716e() {
            this.f26108c.dispose();
            Future<?> future = this.f26110e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f26109d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            mo24712a();
        }
    }

    /* renamed from: d.a.r.g.c$b */
    /* loaded from: classes2.dex */
    static final class C7003b extends AbstractC6888k.AbstractC6890b {

        /* renamed from: b */
        private final RunnableC7002a f26113b;

        /* renamed from: c */
        private final C7004c f26114c;

        /* renamed from: d */
        final AtomicBoolean f26115d = new AtomicBoolean();

        /* renamed from: a */
        private final C6900a f26112a = new C6900a();

        C7003b(RunnableC7002a runnableC7002a) {
            this.f26113b = runnableC7002a;
            this.f26114c = runnableC7002a.mo24713b();
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: c */
        public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f26112a.mo24631e() ? EnumC6923c.INSTANCE : this.f26114c.mo24720d(runnable, j, timeUnit, this.f26112a);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (this.f26115d.compareAndSet(false, true)) {
                this.f26112a.dispose();
                this.f26113b.mo24715d(this.f26114c);
            }
        }
    }

    /* renamed from: d.a.r.g.c$c */
    /* loaded from: classes2.dex */
    public static final class C7004c extends C7006e {

        /* renamed from: c */
        private long f26116c = 0;

        C7004c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: g */
        public long mo24718g() {
            return this.f26116c;
        }

        /* renamed from: h */
        public void mo24719h(long j) {
            this.f26116c = j;
        }
    }

    static {
        C7004c c7004c = new C7004c(new ThreadFactoryC7007f("RxCachedThreadSchedulerShutdown"));
        f26102f = c7004c;
        c7004c.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        ThreadFactoryC7007f threadFactoryC7007f = new ThreadFactoryC7007f("RxCachedThreadScheduler", max);
        f26098b = threadFactoryC7007f;
        f26099c = new ThreadFactoryC7007f("RxCachedWorkerPoolEvictor", max);
        RunnableC7002a runnableC7002a = new RunnableC7002a(0L, null, threadFactoryC7007f);
        f26103g = runnableC7002a;
        runnableC7002a.mo24716e();
    }

    public C7001c() {
        this(f26098b);
    }

    public C7001c(ThreadFactory threadFactory) {
        this.f26104h = threadFactory;
        this.f26105i = new AtomicReference<>(f26103g);
        mo24711d();
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C7003b(this.f26105i.get());
    }

    /* renamed from: d */
    public void mo24711d() {
        RunnableC7002a runnableC7002a = new RunnableC7002a(f26100d, f26101e, this.f26104h);
        if (!this.f26105i.compareAndSet(f26103g, runnableC7002a)) {
            runnableC7002a.mo24716e();
        }
    }
}
