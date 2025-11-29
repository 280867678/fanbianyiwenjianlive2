package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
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

/* loaded from: classes2.dex */
public final class IoScheduler extends Scheduler {

    /* renamed from: b */
    public static final RxThreadFactory f39652b;

    /* renamed from: c */
    public static final RxThreadFactory f39653c;

    /* renamed from: g */
    public static final CachedWorkerPool f39657g;

    /* renamed from: h */
    public final ThreadFactory f39658h;

    /* renamed from: i */
    public final AtomicReference<CachedWorkerPool> f39659i;

    /* renamed from: e */
    public static final TimeUnit f39655e = TimeUnit.SECONDS;

    /* renamed from: d */
    public static final long f39654d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: f */
    public static final ThreadWorker f39656f = new ThreadWorker(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ThreadWorker extends NewThreadWorker {

        /* renamed from: c */
        public long f39670c = 0;

        public ThreadWorker(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        /* renamed from: a */
        public void m4770a(long j) {
            this.f39670c = j;
        }

        /* renamed from: c */
        public long m4769c() {
            return this.f39670c;
        }
    }

    static {
        f39656f.mo124a();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        f39652b = new RxThreadFactory("RxCachedThreadScheduler", max);
        f39653c = new RxThreadFactory("RxCachedWorkerPoolEvictor", max);
        f39657g = new CachedWorkerPool(0L, null, f39652b);
        f39657g.m4771d();
    }

    public IoScheduler() {
        this(f39652b);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new EventLoopWorker(this.f39659i.get());
    }

    /* renamed from: c */
    public void m4776c() {
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(f39654d, f39655e, this.f39658h);
        if (!this.f39659i.compareAndSet(f39657g, cachedWorkerPool)) {
            cachedWorkerPool.m4771d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CachedWorkerPool implements Runnable {

        /* renamed from: a */
        public final long f39660a;

        /* renamed from: b */
        public final ConcurrentLinkedQueue<ThreadWorker> f39661b;

        /* renamed from: c */
        public final CompositeDisposable f39662c;

        /* renamed from: d */
        public final ScheduledExecutorService f39663d;

        /* renamed from: e */
        public final Future<?> f39664e;

        /* renamed from: f */
        public final ThreadFactory f39665f;

        public CachedWorkerPool(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFuture;
            this.f39660a = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f39661b = new ConcurrentLinkedQueue<>();
            this.f39662c = new CompositeDisposable();
            this.f39665f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, IoScheduler.f39653c);
                long j2 = this.f39660a;
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j2, j2, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f39663d = scheduledExecutorService;
            this.f39664e = scheduledFuture;
        }

        /* renamed from: a */
        public void m4774a(ThreadWorker threadWorker) {
            threadWorker.m4770a(m4772c() + this.f39660a);
            this.f39661b.offer(threadWorker);
        }

        /* renamed from: b */
        public ThreadWorker m4773b() {
            if (this.f39662c.mo123d()) {
                return IoScheduler.f39656f;
            }
            while (!this.f39661b.isEmpty()) {
                ThreadWorker poll = this.f39661b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            ThreadWorker threadWorker = new ThreadWorker(this.f39665f);
            this.f39662c.mo5602b(threadWorker);
            return threadWorker;
        }

        /* renamed from: c */
        public long m4772c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        public void m4771d() {
            this.f39662c.mo124a();
            Future<?> future = this.f39664e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f39663d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m4775a();
        }

        /* renamed from: a */
        public void m4775a() {
            if (!this.f39661b.isEmpty()) {
                long c = m4772c();
                Iterator<ThreadWorker> it = this.f39661b.iterator();
                while (it.hasNext()) {
                    ThreadWorker next = it.next();
                    if (next.m4769c() > c) {
                        return;
                    }
                    if (this.f39661b.remove(next)) {
                        this.f39662c.mo5604a(next);
                    }
                }
            }
        }
    }

    public IoScheduler(ThreadFactory threadFactory) {
        this.f39658h = threadFactory;
        this.f39659i = new AtomicReference<>(f39657g);
        m4776c();
    }

    /* loaded from: classes2.dex */
    static final class EventLoopWorker extends Scheduler.Worker {

        /* renamed from: b */
        public final CachedWorkerPool f39667b;

        /* renamed from: c */
        public final ThreadWorker f39668c;

        /* renamed from: d */
        public final AtomicBoolean f39669d = new AtomicBoolean();

        /* renamed from: a */
        public final CompositeDisposable f39666a = new CompositeDisposable();

        public EventLoopWorker(CachedWorkerPool cachedWorkerPool) {
            this.f39667b = cachedWorkerPool;
            this.f39668c = cachedWorkerPool.m4773b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f39669d.compareAndSet(false, true)) {
                this.f39666a.mo124a();
                this.f39667b.m4774a(this.f39668c);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39669d.get();
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            if (this.f39666a.mo123d()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f39668c.m4768a(runnable, j, timeUnit, this.f39666a);
        }
    }
}
