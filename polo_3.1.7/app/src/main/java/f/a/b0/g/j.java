package f.a.b0.g;

import f.a.s;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TrampolineScheduler.java */
/* loaded from: classes2.dex */
public final class j extends s {

    /* renamed from: c  reason: collision with root package name */
    public static final j f14468c = new j();

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f14469b;

        /* renamed from: c  reason: collision with root package name */
        public final c f14470c;

        /* renamed from: d  reason: collision with root package name */
        public final long f14471d;

        public a(Runnable runnable, c cVar, long j) {
            this.f14469b = runnable;
            this.f14470c = cVar;
            this.f14471d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f14470c.f14479e) {
                long a2 = this.f14470c.a(TimeUnit.MILLISECONDS);
                long j = this.f14471d;
                if (j > a2) {
                    try {
                        Thread.sleep(j - a2);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        f.a.e0.a.b(e2);
                        return;
                    }
                }
                if (!this.f14470c.f14479e) {
                    this.f14469b.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f14472b;

        /* renamed from: c  reason: collision with root package name */
        public final long f14473c;

        /* renamed from: d  reason: collision with root package name */
        public final int f14474d;

        /* renamed from: e  reason: collision with root package name */
        public volatile boolean f14475e;

        public b(Runnable runnable, Long l, int i2) {
            this.f14472b = runnable;
            this.f14473c = l.longValue();
            this.f14474d = i2;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            int a2 = f.a.b0.b.b.a(this.f14473c, bVar.f14473c);
            return a2 == 0 ? f.a.b0.b.b.a(this.f14474d, bVar.f14474d) : a2;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends s.c implements f.a.y.b {

        /* renamed from: b  reason: collision with root package name */
        public final PriorityBlockingQueue<b> f14476b = new PriorityBlockingQueue<>();

        /* renamed from: c  reason: collision with root package name */
        public final AtomicInteger f14477c = new AtomicInteger();

        /* renamed from: d  reason: collision with root package name */
        public final AtomicInteger f14478d = new AtomicInteger();

        /* renamed from: e  reason: collision with root package name */
        public volatile boolean f14479e;

        /* compiled from: TrampolineScheduler.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final b f14480b;

            public a(b bVar) {
                this.f14480b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = this.f14480b;
                bVar.f14475e = true;
                c.this.f14476b.remove(bVar);
            }
        }

        @Override // f.a.s.c
        public f.a.y.b a(Runnable runnable) {
            return a(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14479e = true;
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14479e;
        }

        @Override // f.a.s.c
        public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            long a2 = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return a(new a(runnable, this, a2), a2);
        }

        public f.a.y.b a(Runnable runnable, long j) {
            if (this.f14479e) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.f14478d.incrementAndGet());
            this.f14476b.add(bVar);
            if (this.f14477c.getAndIncrement() != 0) {
                return f.a.y.c.a(new a(bVar));
            }
            int i2 = 1;
            while (!this.f14479e) {
                b poll = this.f14476b.poll();
                if (poll == null) {
                    i2 = this.f14477c.addAndGet(-i2);
                    if (i2 == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!poll.f14475e) {
                    poll.f14472b.run();
                }
            }
            this.f14476b.clear();
            return EmptyDisposable.INSTANCE;
        }
    }

    public static j b() {
        return f14468c;
    }

    @Override // f.a.s
    public s.c a() {
        return new c();
    }

    @Override // f.a.s
    public f.a.y.b a(Runnable runnable) {
        f.a.e0.a.a(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // f.a.s
    public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            f.a.e0.a.a(runnable).run();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            f.a.e0.a.b(e2);
        }
        return EmptyDisposable.INSTANCE;
    }
}
