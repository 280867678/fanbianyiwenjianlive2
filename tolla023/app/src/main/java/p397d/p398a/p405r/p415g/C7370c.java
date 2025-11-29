package p397d.p398a.p405r.p415g;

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
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p402o.C7269a;
import p397d.p398a.p405r.p406a.EnumC7292c;

/* renamed from: d.a.r.g.c */
/* loaded from: classes2.dex */
public final class C7370c extends AbstractC7257k {

    /* renamed from: b */
    static final ThreadFactoryC7376f f29705b;

    /* renamed from: c */
    static final ThreadFactoryC7376f f29706c;

    /* renamed from: f */
    static final C7373c f29709f;

    /* renamed from: g */
    static final RunnableC7371a f29710g;

    /* renamed from: h */
    final ThreadFactory f29711h;

    /* renamed from: i */
    final AtomicReference<RunnableC7371a> f29712i;

    /* renamed from: e */
    private static final TimeUnit f29708e = TimeUnit.SECONDS;

    /* renamed from: d */
    private static final long f29707d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: d.a.r.g.c$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7371a implements Runnable {

        /* renamed from: a */
        private final long f29713a;

        /* renamed from: b */
        private final ConcurrentLinkedQueue<C7373c> f29714b;

        /* renamed from: c */
        final C7269a f29715c;

        /* renamed from: d */
        private final ScheduledExecutorService f29716d;

        /* renamed from: e */
        private final Future<?> f29717e;

        /* renamed from: f */
        private final ThreadFactory f29718f;

        RunnableC7371a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f29713a = nanos;
            this.f29714b = new ConcurrentLinkedQueue<>();
            this.f29715c = new C7269a();
            this.f29718f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, C7370c.f29706c);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f29716d = scheduledExecutorService;
            this.f29717e = scheduledFuture;
        }

        /* renamed from: a */
        void m2466a() {
            if (!this.f29714b.isEmpty()) {
                long m2464c = m2464c();
                Iterator<C7373c> it = this.f29714b.iterator();
                while (it.hasNext()) {
                    C7373c next = it.next();
                    if (next.m2461g() > m2464c) {
                        return;
                    }
                    if (this.f29714b.remove(next)) {
                        this.f29715c.mo2541a(next);
                    }
                }
            }
        }

        /* renamed from: b */
        C7373c m2465b() {
            if (this.f29715c.m2556e()) {
                return C7370c.f29709f;
            }
            while (!this.f29714b.isEmpty()) {
                C7373c poll = this.f29714b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C7373c c7373c = new C7373c(this.f29718f);
            this.f29715c.mo2540b(c7373c);
            return c7373c;
        }

        /* renamed from: c */
        long m2464c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        void m2463d(C7373c c7373c) {
            c7373c.m2460h(m2464c() + this.f29713a);
            this.f29714b.offer(c7373c);
        }

        /* renamed from: e */
        void m2462e() {
            this.f29715c.dispose();
            Future<?> future = this.f29717e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f29716d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m2466a();
        }
    }

    /* renamed from: d.a.r.g.c$b */
    /* loaded from: classes2.dex */
    static final class C7372b extends AbstractC7257k.AbstractC7259b {

        /* renamed from: b */
        private final RunnableC7371a f29720b;

        /* renamed from: c */
        private final C7373c f29721c;

        /* renamed from: d */
        final AtomicBoolean f29722d = new AtomicBoolean();

        /* renamed from: a */
        private final C7269a f29719a = new C7269a();

        C7372b(RunnableC7371a runnableC7371a) {
            this.f29720b = runnableC7371a;
            this.f29721c = runnableC7371a.m2465b();
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: c */
        public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f29719a.m2556e() ? EnumC7292c.INSTANCE : this.f29721c.m2459d(runnable, j, timeUnit, this.f29719a);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (this.f29722d.compareAndSet(false, true)) {
                this.f29719a.dispose();
                this.f29720b.m2463d(this.f29721c);
            }
        }
    }

    /* renamed from: d.a.r.g.c$c */
    /* loaded from: classes2.dex */
    public static final class C7373c extends C7375e {

        /* renamed from: c */
        private long f29723c = 0;

        C7373c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: g */
        public long m2461g() {
            return this.f29723c;
        }

        /* renamed from: h */
        public void m2460h(long j) {
            this.f29723c = j;
        }
    }

    static {
        C7373c c7373c = new C7373c(new ThreadFactoryC7376f("RxCachedThreadSchedulerShutdown"));
        f29709f = c7373c;
        c7373c.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        ThreadFactoryC7376f threadFactoryC7376f = new ThreadFactoryC7376f("RxCachedThreadScheduler", max);
        f29705b = threadFactoryC7376f;
        f29706c = new ThreadFactoryC7376f("RxCachedWorkerPoolEvictor", max);
        RunnableC7371a runnableC7371a = new RunnableC7371a(0L, null, threadFactoryC7376f);
        f29710g = runnableC7371a;
        runnableC7371a.m2462e();
    }

    public C7370c() {
        this(f29705b);
    }

    public C7370c(ThreadFactory threadFactory) {
        this.f29711h = threadFactory;
        this.f29712i = new AtomicReference<>(f29710g);
        m2467d();
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7372b(this.f29712i.get());
    }

    /* renamed from: d */
    public void m2467d() {
        RunnableC7371a runnableC7371a = new RunnableC7371a(f29707d, f29708e, this.f29711h);
        if (!this.f29712i.compareAndSet(f29710g, runnableC7371a)) {
            runnableC7371a.m2462e();
        }
    }
}
