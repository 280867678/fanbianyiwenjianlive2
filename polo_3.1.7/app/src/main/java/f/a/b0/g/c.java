package f.a.b0.g;

import f.a.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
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

/* compiled from: IoScheduler.java */
/* loaded from: classes2.dex */
public final class c extends s {

    /* renamed from: e  reason: collision with root package name */
    public static final RxThreadFactory f14436e;

    /* renamed from: f  reason: collision with root package name */
    public static final RxThreadFactory f14437f;
    public static final a k;

    /* renamed from: c  reason: collision with root package name */
    public final ThreadFactory f14441c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference<a> f14442d;

    /* renamed from: h  reason: collision with root package name */
    public static final TimeUnit f14439h = TimeUnit.SECONDS;

    /* renamed from: g  reason: collision with root package name */
    public static final long f14438g = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: i  reason: collision with root package name */
    public static final C0176c f14440i = new C0176c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
    public static boolean j = Boolean.getBoolean("rx2.io-scheduled-release");

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b extends s.c implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        public final a f14450c;

        /* renamed from: d  reason: collision with root package name */
        public final C0176c f14451d;

        /* renamed from: e  reason: collision with root package name */
        public final AtomicBoolean f14452e = new AtomicBoolean();

        /* renamed from: b  reason: collision with root package name */
        public final f.a.y.a f14449b = new f.a.y.a();

        public b(a aVar) {
            this.f14450c = aVar;
            this.f14451d = aVar.b();
        }

        @Override // f.a.s.c
        public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f14449b.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f14451d.a(runnable, j, timeUnit, this.f14449b);
        }

        @Override // f.a.y.b
        public void dispose() {
            if (this.f14452e.compareAndSet(false, true)) {
                this.f14449b.dispose();
                if (c.j) {
                    this.f14451d.a(this, 0L, TimeUnit.NANOSECONDS, (f.a.b0.a.a) null);
                } else {
                    this.f14450c.a(this.f14451d);
                }
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14452e.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14450c.a(this.f14451d);
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: f.a.b0.g.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0176c extends e {

        /* renamed from: d  reason: collision with root package name */
        public long f14453d = 0;

        public C0176c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        public void a(long j) {
            this.f14453d = j;
        }

        public long b() {
            return this.f14453d;
        }
    }

    static {
        f14440i.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        f14436e = new RxThreadFactory("RxCachedThreadScheduler", max);
        f14437f = new RxThreadFactory("RxCachedWorkerPoolEvictor", max);
        k = new a(0L, null, f14436e);
        k.d();
    }

    public c() {
        this(f14436e);
    }

    @Override // f.a.s
    public s.c a() {
        return new b(this.f14442d.get());
    }

    public void b() {
        a aVar = new a(f14438g, f14439h, this.f14441c);
        if (!this.f14442d.compareAndSet(k, aVar)) {
            aVar.d();
        }
    }

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final long f14443b;

        /* renamed from: c  reason: collision with root package name */
        public final ConcurrentLinkedQueue<C0176c> f14444c;

        /* renamed from: d  reason: collision with root package name */
        public final f.a.y.a f14445d;

        /* renamed from: e  reason: collision with root package name */
        public final ScheduledExecutorService f14446e;

        /* renamed from: f  reason: collision with root package name */
        public final Future<?> f14447f;

        /* renamed from: g  reason: collision with root package name */
        public final ThreadFactory f14448g;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            this.f14443b = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f14444c = new ConcurrentLinkedQueue<>();
            this.f14445d = new f.a.y.a();
            this.f14448g = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, c.f14437f);
                long j2 = this.f14443b;
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j2, j2, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f14446e = scheduledExecutorService;
            this.f14447f = scheduledFuture;
        }

        public void a(C0176c cVar) {
            cVar.a(c() + this.f14443b);
            this.f14444c.offer(cVar);
        }

        public C0176c b() {
            if (this.f14445d.isDisposed()) {
                return c.f14440i;
            }
            while (!this.f14444c.isEmpty()) {
                C0176c poll = this.f14444c.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C0176c cVar = new C0176c(this.f14448g);
            this.f14445d.b(cVar);
            return cVar;
        }

        public long c() {
            return System.nanoTime();
        }

        public void d() {
            this.f14445d.dispose();
            Future<?> future = this.f14447f;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f14446e;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        public void a() {
            if (!this.f14444c.isEmpty()) {
                long c2 = c();
                Iterator<C0176c> it = this.f14444c.iterator();
                while (it.hasNext()) {
                    C0176c next = it.next();
                    if (next.b() > c2) {
                        return;
                    }
                    if (this.f14444c.remove(next)) {
                        this.f14445d.a(next);
                    }
                }
            }
        }
    }

    public c(ThreadFactory threadFactory) {
        this.f14441c = threadFactory;
        this.f14442d = new AtomicReference<>(k);
        b();
    }
}
