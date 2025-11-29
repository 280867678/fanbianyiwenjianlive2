package tencent.p207fs;

import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;
import tencent.p640tr.Disposable;
import tencent.p640tr.RunnableDisposable;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.fs.k */
/* loaded from: classes.dex */
public final class TrampolineScheduler extends AbstractC5237j {

    /* renamed from: a */
    public static final TrampolineScheduler f9453a = new TrampolineScheduler();

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: tencent.fs.k$a */
    /* loaded from: classes.dex */
    public static final class RunnableC2059a implements Runnable {

        /* renamed from: a */
        public final Runnable f9454a;

        /* renamed from: b */
        public final C2061c f9455b;

        /* renamed from: c */
        public final long f9456c;

        public RunnableC2059a(Runnable runnable, C2061c cVar, long j) {
            this.f9454a = runnable;
            this.f9455b = cVar;
            this.f9456c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f9455b.f9464d) {
                long a = this.f9455b.m3715a(TimeUnit.MILLISECONDS);
                long j = this.f9456c;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        RxJavaPlugins.m7678m(e);
                        return;
                    }
                }
                if (!this.f9455b.f9464d) {
                    this.f9454a.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: tencent.fs.k$b */
    /* loaded from: classes.dex */
    public static final class C2060b implements Comparable<C2060b> {

        /* renamed from: a */
        public final Runnable f9457a;

        /* renamed from: b */
        public final long f9458b;

        /* renamed from: c */
        public final int f9459c;

        /* renamed from: d */
        public volatile boolean f9460d;

        public C2060b(Runnable runnable, Long l, int i) {
            this.f9457a = runnable;
            this.f9458b = l.longValue();
            this.f9459c = i;
        }

        @Override // java.lang.Comparable
        public int compareTo(C2060b bVar) {
            C2060b bVar2 = bVar;
            int i = (this.f9458b > bVar2.f9458b ? 1 : (this.f9458b == bVar2.f9458b ? 0 : -1));
            int i2 = 1;
            int i3 = i < 0 ? -1 : i > 0 ? 1 : 0;
            if (i3 != 0) {
                return i3;
            }
            int i4 = this.f9459c;
            int i5 = bVar2.f9459c;
            if (i4 < i5) {
                i2 = -1;
            } else if (i4 <= i5) {
                i2 = 0;
            }
            return i2;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: tencent.fs.k$c */
    /* loaded from: classes.dex */
    public static final class C2061c extends AbstractC5237j.AbstractC5239b implements Disposable {

        /* renamed from: a */
        public final PriorityBlockingQueue<C2060b> f9461a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        public final AtomicInteger f9462b = new AtomicInteger();

        /* renamed from: c */
        public final AtomicInteger f9463c = new AtomicInteger();

        /* renamed from: d */
        public volatile boolean f9464d;

        /* compiled from: TrampolineScheduler.java */
        /* renamed from: tencent.fs.k$c$a */
        /* loaded from: classes.dex */
        public final class RunnableC2062a implements Runnable {

            /* renamed from: a */
            public final C2060b f9465a;

            public RunnableC2062a(C2060b bVar) {
                this.f9465a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f9465a.f9460d = true;
                C2061c.this.f9461a.remove(this.f9465a);
            }
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: b */
        public Disposable mo3714b(Runnable runnable) {
            return m8530d(runnable, m3715a(TimeUnit.MILLISECONDS));
        }

        @Override // tencent.p578rr.AbstractC5237j.AbstractC5239b
        /* renamed from: c */
        public Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j) + m3715a(TimeUnit.MILLISECONDS);
            return m8530d(new RunnableC2059a(runnable, this, millis), millis);
        }

        /* renamed from: d */
        public Disposable m8530d(Runnable runnable, long j) {
            EmptyDisposable cVar = EmptyDisposable.INSTANCE;
            if (this.f9464d) {
                return cVar;
            }
            C2060b bVar = new C2060b(runnable, Long.valueOf(j), this.f9463c.incrementAndGet());
            this.f9461a.add(bVar);
            if (this.f9462b.getAndIncrement() != 0) {
                return new RunnableDisposable(new RunnableC2062a(bVar));
            }
            int i = 1;
            while (!this.f9464d) {
                C2060b poll = this.f9461a.poll();
                if (poll == null) {
                    i = this.f9462b.addAndGet(-i);
                    if (i == 0) {
                        return cVar;
                    }
                } else if (!poll.f9460d) {
                    poll.f9457a.run();
                }
            }
            this.f9461a.clear();
            return cVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f9464d = true;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f9464d;
        }
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: a */
    public AbstractC5237j.AbstractC5239b mo3435a() {
        return new C2061c();
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: b */
    public Disposable mo3716b(Runnable runnable) {
        runnable.run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // tencent.p578rr.AbstractC5237j
    /* renamed from: c */
    public Disposable mo3434c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            Objects.requireNonNull(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m7678m(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
