package p392d.p393a.p400r.p410g;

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
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p397o.C6927a;
import p392d.p393a.p400r.p401a.EnumC6950c;

/* renamed from: d.a.r.g.c */
/* loaded from: classes2.dex */
public final class C7028c extends AbstractC6915k {

    /* renamed from: b */
    static final ThreadFactoryC7034f f28947b;

    /* renamed from: c */
    static final ThreadFactoryC7034f f28948c;

    /* renamed from: f */
    static final C7031c f28951f;

    /* renamed from: g */
    static final RunnableC7029a f28952g;

    /* renamed from: h */
    final ThreadFactory f28953h;

    /* renamed from: i */
    final AtomicReference<RunnableC7029a> f28954i;

    /* renamed from: e */
    private static final TimeUnit f28950e = TimeUnit.SECONDS;

    /* renamed from: d */
    private static final long f28949d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: d.a.r.g.c$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7029a implements Runnable {

        /* renamed from: a */
        private final long f28955a;

        /* renamed from: b */
        private final ConcurrentLinkedQueue<C7031c> f28956b;

        /* renamed from: c */
        final C6927a f28957c;

        /* renamed from: d */
        private final ScheduledExecutorService f28958d;

        /* renamed from: e */
        private final Future<?> f28959e;

        /* renamed from: f */
        private final ThreadFactory f28960f;

        RunnableC7029a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f28955a = nanos;
            this.f28956b = new ConcurrentLinkedQueue<>();
            this.f28957c = new C6927a();
            this.f28960f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, C7028c.f28948c);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f28958d = scheduledExecutorService;
            this.f28959e = scheduledFuture;
        }

        /* renamed from: a */
        void m2337a() {
            if (!this.f28956b.isEmpty()) {
                long m2335c = m2335c();
                Iterator<C7031c> it = this.f28956b.iterator();
                while (it.hasNext()) {
                    C7031c next = it.next();
                    if (next.m2332g() > m2335c) {
                        return;
                    }
                    if (this.f28956b.remove(next)) {
                        this.f28957c.mo2412a(next);
                    }
                }
            }
        }

        /* renamed from: b */
        C7031c m2336b() {
            if (this.f28957c.m2427e()) {
                return C7028c.f28951f;
            }
            while (!this.f28956b.isEmpty()) {
                C7031c poll = this.f28956b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C7031c c7031c = new C7031c(this.f28960f);
            this.f28957c.mo2411b(c7031c);
            return c7031c;
        }

        /* renamed from: c */
        long m2335c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        void m2334d(C7031c c7031c) {
            c7031c.m2331h(m2335c() + this.f28955a);
            this.f28956b.offer(c7031c);
        }

        /* renamed from: e */
        void m2333e() {
            this.f28957c.dispose();
            Future<?> future = this.f28959e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f28958d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m2337a();
        }
    }

    /* renamed from: d.a.r.g.c$b */
    /* loaded from: classes2.dex */
    static final class C7030b extends AbstractC6915k.AbstractC6917b {

        /* renamed from: b */
        private final RunnableC7029a f28962b;

        /* renamed from: c */
        private final C7031c f28963c;

        /* renamed from: d */
        final AtomicBoolean f28964d = new AtomicBoolean();

        /* renamed from: a */
        private final C6927a f28961a = new C6927a();

        C7030b(RunnableC7029a runnableC7029a) {
            this.f28962b = runnableC7029a;
            this.f28963c = runnableC7029a.m2336b();
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: c */
        public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f28961a.m2427e() ? EnumC6950c.INSTANCE : this.f28963c.m2330d(runnable, j, timeUnit, this.f28961a);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (this.f28964d.compareAndSet(false, true)) {
                this.f28961a.dispose();
                this.f28962b.m2334d(this.f28963c);
            }
        }
    }

    /* renamed from: d.a.r.g.c$c */
    /* loaded from: classes2.dex */
    public static final class C7031c extends C7033e {

        /* renamed from: c */
        private long f28965c = 0;

        C7031c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: g */
        public long m2332g() {
            return this.f28965c;
        }

        /* renamed from: h */
        public void m2331h(long j) {
            this.f28965c = j;
        }
    }

    static {
        C7031c c7031c = new C7031c(new ThreadFactoryC7034f("RxCachedThreadSchedulerShutdown"));
        f28951f = c7031c;
        c7031c.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        ThreadFactoryC7034f threadFactoryC7034f = new ThreadFactoryC7034f("RxCachedThreadScheduler", max);
        f28947b = threadFactoryC7034f;
        f28948c = new ThreadFactoryC7034f("RxCachedWorkerPoolEvictor", max);
        RunnableC7029a runnableC7029a = new RunnableC7029a(0L, null, threadFactoryC7034f);
        f28952g = runnableC7029a;
        runnableC7029a.m2333e();
    }

    public C7028c() {
        this(f28947b);
    }

    public C7028c(ThreadFactory threadFactory) {
        this.f28953h = threadFactory;
        this.f28954i = new AtomicReference<>(f28952g);
        m2338d();
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C7030b(this.f28954i.get());
    }

    /* renamed from: d */
    public void m2338d() {
        RunnableC7029a runnableC7029a = new RunnableC7029a(f28949d, f28950e, this.f28953h);
        if (!this.f28954i.compareAndSet(f28952g, runnableC7029a)) {
            runnableC7029a.m2333e();
        }
    }
}
