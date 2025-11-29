package io1.reactivex.p484b0.p495g;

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
import io1.reactivex.AbstractC6211s;
import io1.reactivex.p484b0.p485a.DisposableContainer;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.g.c */
/* loaded from: classes2.dex */
public final class IoScheduler extends AbstractC6211s {

    /* renamed from: e */
    public static final RxThreadFactory f20703e;

    /* renamed from: f */
    public static final RxThreadFactory f20704f;

    /* renamed from: k */
    public static final RunnableC6190a f20709k;

    /* renamed from: c */
    public final ThreadFactory f20710c;

    /* renamed from: d */
    public final AtomicReference<RunnableC6190a> f20711d;

    /* renamed from: h */
    public static final TimeUnit f20706h = TimeUnit.SECONDS;

    /* renamed from: g */
    public static final long f20705g = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: i */
    public static final C6192c f20707i = new C6192c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));

    /* renamed from: j */
    public static boolean f20708j = Boolean.getBoolean("rx2.io-scheduled-release");

    /* compiled from: IoScheduler.java */
    /* renamed from: f.a.b0.g.c$b */
    /* loaded from: classes2.dex */
    public static final class RunnableC6191b extends AbstractC6211s.AbstractC6214c implements Runnable {

        /* renamed from: c */
        public final RunnableC6190a f20719c;

        /* renamed from: d */
        public final C6192c f20720d;

        /* renamed from: e */
        public final AtomicBoolean f20721e = new AtomicBoolean();

        /* renamed from: b */
        public final CompositeDisposable f20718b = new CompositeDisposable();

        public RunnableC6191b(RunnableC6190a aVar) {
            this.f20719c = aVar;
            this.f20720d = aVar.m661b();
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f20718b.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f20720d.m655a(runnable, j, timeUnit, this.f20718b);
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (this.f20721e.compareAndSet(false, true)) {
                this.f20718b.dispose();
                if (IoScheduler.f20708j) {
                    this.f20720d.m655a(this, 0L, TimeUnit.NANOSECONDS, (DisposableContainer) null);
                } else {
                    this.f20719c.m662a(this.f20720d);
                }
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20721e.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20719c.m662a(this.f20720d);
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: f.a.b0.g.c$c */
    /* loaded from: classes2.dex */
    public static final class C6192c extends NewThreadWorker {

        /* renamed from: d */
        public long f20722d = 0;

        public C6192c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: a */
        public void m658a(long j) {
            this.f20722d = j;
        }

        /* renamed from: b */
        public long m657b() {
            return this.f20722d;
        }
    }

    static {
        f20707i.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        f20703e = new RxThreadFactory("RxCachedThreadScheduler", max);
        f20704f = new RxThreadFactory("RxCachedWorkerPoolEvictor", max);
        f20709k = new RunnableC6190a(0L, null, f20703e);
        f20709k.m659d();
    }

    public IoScheduler() {
        this(f20703e);
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new RunnableC6191b(this.f20711d.get());
    }

    /* renamed from: b */
    public void m664b() {
        RunnableC6190a aVar = new RunnableC6190a(f20705g, f20706h, this.f20710c);
        if (!this.f20711d.compareAndSet(f20709k, aVar)) {
            aVar.m659d();
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: f.a.b0.g.c$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6190a implements Runnable {

        /* renamed from: b */
        public final long f20712b;

        /* renamed from: c */
        public final ConcurrentLinkedQueue<C6192c> f20713c;

        /* renamed from: d */
        public final CompositeDisposable f20714d;

        /* renamed from: e */
        public final ScheduledExecutorService f20715e;

        /* renamed from: f */
        public final Future<?> f20716f;

        /* renamed from: g */
        public final ThreadFactory f20717g;

        public RunnableC6190a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            this.f20712b = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f20713c = new ConcurrentLinkedQueue<>();
            this.f20714d = new CompositeDisposable();
            this.f20717g = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, IoScheduler.f20704f);
                long j2 = this.f20712b;
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j2, j2, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f20715e = scheduledExecutorService;
            this.f20716f = scheduledFuture;
        }

        /* renamed from: a */
        public void m662a(C6192c cVar) {
            cVar.m658a(m660c() + this.f20712b);
            this.f20713c.offer(cVar);
        }

        /* renamed from: b */
        public C6192c m661b() {
            if (this.f20714d.isDisposed()) {
                return IoScheduler.f20707i;
            }
            while (!this.f20713c.isEmpty()) {
                C6192c poll = this.f20713c.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C6192c cVar = new C6192c(this.f20717g);
            this.f20714d.mo446b(cVar);
            return cVar;
        }

        /* renamed from: c */
        public long m660c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        public void m659d() {
            this.f20714d.dispose();
            Future<?> future = this.f20716f;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f20715e;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m663a();
        }

        /* renamed from: a */
        public void m663a() {
            if (!this.f20713c.isEmpty()) {
                long c = m660c();
                Iterator<C6192c> it = this.f20713c.iterator();
                while (it.hasNext()) {
                    C6192c next = it.next();
                    if (next.m657b() > c) {
                        return;
                    }
                    if (this.f20713c.remove(next)) {
                        this.f20714d.mo447a(next);
                    }
                }
            }
        }
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f20710c = threadFactory;
        this.f20711d = new AtomicReference<>(f20709k);
        m664b();
    }
}
