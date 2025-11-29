package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.disposables.EmptyDisposable;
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

/* renamed from: io.reactivex.internal.schedulers.e */
/* loaded from: classes3.dex */
public final class C18487e extends AbstractC17743ah {

    /* renamed from: b */
    static final RxThreadFactory f58848b;

    /* renamed from: c */
    static final RxThreadFactory f58849c;

    /* renamed from: g */
    static final RunnableC18488a f58851g;

    /* renamed from: h */
    private static final String f58852h = "RxCachedThreadScheduler";

    /* renamed from: i */
    private static final String f58853i = "RxCachedWorkerPoolEvictor";

    /* renamed from: j */
    private static final long f58854j = 60;

    /* renamed from: l */
    private static final String f58856l = "rx2.io-priority";

    /* renamed from: e */
    final ThreadFactory f58857e;

    /* renamed from: f */
    final AtomicReference<RunnableC18488a> f58858f;

    /* renamed from: k */
    private static final TimeUnit f58855k = TimeUnit.SECONDS;

    /* renamed from: d */
    static final C18490c f58850d = new C18490c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));

    static {
        f58850d.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger(f58856l, 5).intValue()));
        f58848b = new RxThreadFactory(f58852h, max);
        f58849c = new RxThreadFactory(f58853i, max);
        f58851g = new RunnableC18488a(0L, null, f58848b);
        f58851g.m16629d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.e$a */
    /* loaded from: classes3.dex */
    public static final class RunnableC18488a implements Runnable {

        /* renamed from: a */
        final C17788a f58859a;

        /* renamed from: b */
        private final long f58860b;

        /* renamed from: c */
        private final ConcurrentLinkedQueue<C18490c> f58861c;

        /* renamed from: d */
        private final ScheduledExecutorService f58862d;

        /* renamed from: e */
        private final Future<?> f58863e;

        /* renamed from: f */
        private final ThreadFactory f58864f;

        RunnableC18488a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            this.f58860b = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f58861c = new ConcurrentLinkedQueue<>();
            this.f58859a = new C17788a();
            this.f58864f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, C18487e.f58849c);
                long j2 = this.f58860b;
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j2, j2, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f58862d = scheduledExecutorService;
            this.f58863e = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            m16631b();
        }

        /* renamed from: a */
        C18490c m16633a() {
            if (this.f58859a.isDisposed()) {
                return C18487e.f58850d;
            }
            while (!this.f58861c.isEmpty()) {
                C18490c poll = this.f58861c.poll();
                if (poll != null) {
                    return poll;
                }
            }
            C18490c cVar = new C18490c(this.f58864f);
            this.f58859a.mo16997a(cVar);
            return cVar;
        }

        /* renamed from: a */
        void m16632a(C18490c cVar) {
            cVar.m16627a(m16630c() + this.f58860b);
            this.f58861c.offer(cVar);
        }

        /* renamed from: b */
        void m16631b() {
            if (!this.f58861c.isEmpty()) {
                long c = m16630c();
                Iterator<C18490c> it2 = this.f58861c.iterator();
                while (it2.hasNext()) {
                    C18490c next = it2.next();
                    if (next.m16628a() > c) {
                        return;
                    }
                    if (this.f58861c.remove(next)) {
                        this.f58859a.mo16994b(next);
                    }
                }
            }
        }

        /* renamed from: c */
        long m16630c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        void m16629d() {
            this.f58859a.dispose();
            Future<?> future = this.f58863e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f58862d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    public C18487e() {
        this(f58848b);
    }

    public C18487e(ThreadFactory threadFactory) {
        this.f58857e = threadFactory;
        this.f58858f = new AtomicReference<>(f58851g);
        mo16612c();
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: c */
    public void mo16612c() {
        RunnableC18488a aVar = new RunnableC18488a(f58854j, f58855k, this.f58857e);
        if (!this.f58858f.compareAndSet(f58851g, aVar)) {
            aVar.m16629d();
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: d */
    public void mo16611d() {
        RunnableC18488a aVar;
        RunnableC18488a aVar2;
        do {
            aVar = this.f58858f.get();
            aVar2 = f58851g;
            if (aVar == aVar2) {
                return;
            }
        } while (!this.f58858f.compareAndSet(aVar, aVar2));
        aVar.m16629d();
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C18489b(this.f58858f.get());
    }

    /* renamed from: e */
    public int m16634e() {
        return this.f58858f.get().f58859a.m17129b();
    }

    /* renamed from: io.reactivex.internal.schedulers.e$b */
    /* loaded from: classes3.dex */
    static final class C18489b extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        final AtomicBoolean f58865a = new AtomicBoolean();

        /* renamed from: b */
        private final C17788a f58866b = new C17788a();

        /* renamed from: c */
        private final RunnableC18488a f58867c;

        /* renamed from: d */
        private final C18490c f58868d;

        C18489b(RunnableC18488a aVar) {
            this.f58867c = aVar;
            this.f58868d = aVar.m16633a();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.f58865a.compareAndSet(false, true)) {
                this.f58866b.dispose();
                this.f58867c.m16632a(this.f58868d);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58865a.get();
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            if (this.f58866b.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f58868d.m16626a(runnable, j, timeUnit, this.f58866b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.e$c */
    /* loaded from: classes3.dex */
    public static final class C18490c extends C18492g {

        /* renamed from: b */
        private long f58869b = 0;

        C18490c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: a */
        public long m16628a() {
            return this.f58869b;
        }

        /* renamed from: a */
        public void m16627a(long j) {
            this.f58869b = j;
        }
    }
}
