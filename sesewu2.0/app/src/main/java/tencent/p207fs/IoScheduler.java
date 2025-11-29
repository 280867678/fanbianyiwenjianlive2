package tencent.p207fs;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.CompositeDisposable;
import tencent.p640tr.Disposable;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.fs.c */
/* loaded from: classes.dex */
public final class IoScheduler extends AbstractC5237j {

    /* renamed from: c */
    public static final RxThreadFactory f9416c;

    /* renamed from: d */
    public static final RxThreadFactory f9417d;

    /* renamed from: g */
    public static final C2055c f9420g;

    /* renamed from: h */
    public static final RunnableC2053a f9421h;

    /* renamed from: a */
    public final ThreadFactory f9422a;

    /* renamed from: b */
    public final AtomicReference<RunnableC2053a> f9423b;

    /* renamed from: f */
    public static final TimeUnit f9419f = TimeUnit.SECONDS;

    /* renamed from: e */
    public static final long f9418e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* compiled from: IoScheduler.java */
    /* renamed from: tencent.fs.c$a */
    /* loaded from: classes.dex */
    public static final class RunnableC2053a implements Runnable {

        /* renamed from: a */
        public final long f9424a;

        /* renamed from: b */
        public final ConcurrentLinkedQueue<C2055c> f9425b;

        /* renamed from: c */
        public final CompositeDisposable f9426c;

        /* renamed from: d */
        public final ScheduledExecutorService f9427d;

        /* renamed from: e */
        public final Future<?> f9428e;

        /* renamed from: f */
        public final ThreadFactory f9429f;

        public RunnableC2053a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f9424a = nanos;
            this.f9425b = new ConcurrentLinkedQueue<>();
            this.f9426c = new CompositeDisposable();
            this.f9429f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, IoScheduler.f9417d);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f9427d = scheduledExecutorService;
            this.f9428e = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f9425b.isEmpty()) {
                long nanoTime = System.nanoTime();
                Iterator<C2055c> it = this.f9425b.iterator();
                while (it.hasNext()) {
                    C2055c next = it.next();
                    if (next.f9434c > nanoTime) {
                        return;
                    }
                    if (this.f9425b.remove(next) && this.f9426c.mo1731a(next)) {
                        next.mo21f();
                    }
                }
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: tencent.fs.c$b */
    /* loaded from: classes.dex */
    public static final class C2054b extends AbstractC5237j.AbstractC5239b {

        /* renamed from: b */
        public final RunnableC2053a f9431b;

        /* renamed from: c */
        public final C2055c f9432c;

        /* renamed from: d */
        public final AtomicBoolean f9433d = new AtomicBoolean();

        /* renamed from: a */
        public final CompositeDisposable f9430a = new CompositeDisposable();

        public C2054b(RunnableC2053a aVar) {
            C2055c cVar;
            C2055c cVar2;
            this.f9431b = aVar;
            if (aVar.f9426c.f20886b) {
                cVar = IoScheduler.f9420g;
            } else {
                while (true) {
                    if (aVar.f9425b.isEmpty()) {
                        cVar2 = new C2055c(aVar.f9429f);
                        aVar.f9426c.mo1729c(cVar2);
                        break;
                    }
                    cVar2 = aVar.f9425b.poll();
                    if (cVar2 != null) {
                        break;
                    }
                }
                cVar = cVar2;
            }
            this.f9432c = cVar;
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: c */
        public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f9430a.f20886b) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f9432c.m8533d(runnable, j, timeUnit, this.f9430a);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (this.f9433d.compareAndSet(false, true)) {
                this.f9430a.mo21f();
                RunnableC2053a aVar = this.f9431b;
                C2055c cVar = this.f9432c;
                Objects.requireNonNull(aVar);
                cVar.f9434c = System.nanoTime() + aVar.f9424a;
                aVar.f9425b.offer(cVar);
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f9433d.get();
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: tencent.fs.c$c */
    /* loaded from: classes.dex */
    public static final class C2055c extends NewThreadWorker {

        /* renamed from: c */
        public long f9434c = 0;

        public C2055c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        C2055c cVar = new C2055c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f9420g = cVar;
        cVar.mo21f();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory fVar = new RxThreadFactory("RxCachedThreadScheduler", max);
        f9416c = fVar;
        f9417d = new RxThreadFactory("RxCachedWorkerPoolEvictor", max);
        RunnableC2053a aVar = new RunnableC2053a(0L, null, fVar);
        f9421h = aVar;
        aVar.f9426c.mo21f();
        Future<?> future = aVar.f9428e;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f9427d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public IoScheduler() {
        RxThreadFactory fVar = f9416c;
        this.f9422a = fVar;
        RunnableC2053a aVar = f9421h;
        AtomicReference<RunnableC2053a> atomicReference = new AtomicReference<>(aVar);
        this.f9423b = atomicReference;
        RunnableC2053a aVar2 = new RunnableC2053a(f9418e, f9419f, fVar);
        if (!atomicReference.compareAndSet(aVar, aVar2)) {
            aVar2.f9426c.mo21f();
            Future<?> future = aVar2.f9428e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = aVar2.f9427d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new C2054b(this.f9423b.get());
    }
}
