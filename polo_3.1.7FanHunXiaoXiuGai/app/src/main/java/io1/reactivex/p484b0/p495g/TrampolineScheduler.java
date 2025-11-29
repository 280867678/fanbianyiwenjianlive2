package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.disposables.Disposables;

/* renamed from: f.a.b0.g.j */
/* loaded from: classes2.dex */
public final class TrampolineScheduler extends AbstractC6211s {

    /* renamed from: c */
    public static final TrampolineScheduler f20737c = new TrampolineScheduler();

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: f.a.b0.g.j$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6196a implements Runnable {

        /* renamed from: b */
        public final Runnable f20738b;

        /* renamed from: c */
        public final C6198c f20739c;

        /* renamed from: d */
        public final long f20740d;

        public RunnableC6196a(Runnable runnable, C6198c cVar, long j) {
            this.f20738b = runnable;
            this.f20739c = cVar;
            this.f20740d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f20739c.f20748e) {
                long a = this.f20739c.m462a(TimeUnit.MILLISECONDS);
                long j = this.f20740d;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        RxJavaPlugins.m586b(e);
                        return;
                    }
                }
                if (!this.f20739c.f20748e) {
                    this.f20738b.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: f.a.b0.g.j$b */
    /* loaded from: classes2.dex */
    public static final class C6197b implements Comparable<C6197b> {

        /* renamed from: b */
        public final Runnable f20741b;

        /* renamed from: c */
        public final long f20742c;

        /* renamed from: d */
        public final int f20743d;

        /* renamed from: e */
        public volatile boolean f20744e;

        public C6197b(Runnable runnable, Long l, int i) {
            this.f20741b = runnable;
            this.f20742c = l.longValue();
            this.f20743d = i;
        }

        /* renamed from: a */
        public int compareTo(C6197b bVar) {
            int a = ObjectHelper.m696a(this.f20742c, bVar.f20742c);
            return a == 0 ? ObjectHelper.m698a(this.f20743d, bVar.f20743d) : a;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: f.a.b0.g.j$c */
    /* loaded from: classes2.dex */
    public static final class C6198c extends AbstractC6211s.AbstractC6214c implements Disposable {

        /* renamed from: b */
        public final PriorityBlockingQueue<C6197b> f20745b = new PriorityBlockingQueue<>();

        /* renamed from: c */
        public final AtomicInteger f20746c = new AtomicInteger();

        /* renamed from: d */
        public final AtomicInteger f20747d = new AtomicInteger();

        /* renamed from: e */
        public volatile boolean f20748e;

        /* compiled from: TrampolineScheduler.java */
        /* renamed from: f.a.b0.g.j$c$a */
        /* loaded from: classes2.dex */
        public final class RunnableC6199a implements Runnable {

            /* renamed from: b */
            public final C6197b f20749b;

            public RunnableC6199a(C6197b bVar) {
                this.f20749b = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C6197b bVar = this.f20749b;
                bVar.f20744e = true;
                C6198c.this.f20745b.remove(bVar);
            }
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo464a(Runnable runnable) {
            return m642a(runnable, m462a(TimeUnit.MILLISECONDS));
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20748e = true;
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20748e;
        }

        @Override // p481f.p482a.AbstractC6211s.AbstractC6214c
        /* renamed from: a */
        public Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit) {
            long a = m462a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m642a(new RunnableC6196a(runnable, this, a), a);
        }

        /* renamed from: a */
        public Disposable m642a(Runnable runnable, long j) {
            if (this.f20748e) {
                return EmptyDisposable.INSTANCE;
            }
            C6197b bVar = new C6197b(runnable, Long.valueOf(j), this.f20747d.incrementAndGet());
            this.f20745b.add(bVar);
            if (this.f20746c.getAndIncrement() != 0) {
                return Disposables.m443a(new RunnableC6199a(bVar));
            }
            int i = 1;
            while (!this.f20748e) {
                C6197b poll = this.f20745b.poll();
                if (poll == null) {
                    i = this.f20746c.addAndGet(-i);
                    if (i == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!poll.f20744e) {
                    poll.f20741b.run();
                }
            }
            this.f20745b.clear();
            return EmptyDisposable.INSTANCE;
        }
    }

    /* renamed from: b */
    public static TrampolineScheduler m644b() {
        return f20737c;
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public AbstractC6211s.AbstractC6214c mo452a() {
        return new C6198c();
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo467a(Runnable runnable) {
        RxJavaPlugins.m590a(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // p481f.p482a.AbstractC6211s
    /* renamed from: a */
    public Disposable mo451a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            RxJavaPlugins.m590a(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m586b(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
