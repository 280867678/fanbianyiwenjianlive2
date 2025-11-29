package io1.reactivex;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import io1.reactivex.p484b0.p495g.NewThreadWorker;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.schedulers.SchedulerRunnableIntrospection;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* compiled from: Scheduler.java */
/* renamed from: f.a.s */
/* loaded from: classes2.dex */
public abstract class AbstractC6211s {

    /* renamed from: a */
    public static boolean f20833a = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* renamed from: b */
    public static final long f20834b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: Scheduler.java */
    /* renamed from: f.a.s$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6212a implements Disposable, Runnable, SchedulerRunnableIntrospection {

        /* renamed from: b */
        public final Runnable f20835b;

        /* renamed from: c */
        public final AbstractC6214c f20836c;

        /* renamed from: d */
        public Thread f20837d;

        public RunnableC6212a(Runnable runnable, AbstractC6214c cVar) {
            this.f20835b = runnable;
            this.f20836c = cVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (this.f20837d == Thread.currentThread()) {
                AbstractC6214c cVar = this.f20836c;
                if (cVar instanceof NewThreadWorker) {
                    ((NewThreadWorker) cVar).m656a();
                    return;
                }
            }
            this.f20836c.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20836c.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20837d = Thread.currentThread();
            try {
                this.f20835b.run();
            } finally {
                dispose();
                this.f20837d = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: f.a.s$b */
    /* loaded from: classes2.dex */
    public static final class RunnableC6213b implements Disposable, Runnable, SchedulerRunnableIntrospection {

        /* renamed from: b */
        public final Runnable f20838b;

        /* renamed from: c */
        public final AbstractC6214c f20839c;

        /* renamed from: d */
        public volatile boolean f20840d;

        public RunnableC6213b(Runnable runnable, AbstractC6214c cVar) {
            this.f20838b = runnable;
            this.f20839c = cVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20840d = true;
            this.f20839c.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20840d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f20840d) {
                try {
                    this.f20838b.run();
                } catch (Throwable th) {
                    Exceptions.m440b(th);
                    this.f20839c.dispose();
                    throw ExceptionHelper.m102b(th);
                }
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: f.a.s$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6214c implements Disposable {

        /* compiled from: Scheduler.java */
        /* renamed from: f.a.s$c$a */
        /* loaded from: classes2.dex */
        public final class RunnableC6215a implements Runnable, SchedulerRunnableIntrospection {

            /* renamed from: b */
            public final Runnable f20841b;

            /* renamed from: c */
            public final SequentialDisposable f20842c;

            /* renamed from: d */
            public final long f20843d;

            /* renamed from: e */
            public long f20844e;

            /* renamed from: f */
            public long f20845f;

            /* renamed from: g */
            public long f20846g;

            public RunnableC6215a(long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
                this.f20841b = runnable;
                this.f20842c = sequentialDisposable;
                this.f20843d = j3;
                this.f20845f = j2;
                this.f20846g = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.f20841b.run();
                if (!this.f20842c.isDisposed()) {
                    long a = AbstractC6214c.this.m462a(TimeUnit.NANOSECONDS);
                    long j2 = AbstractC6211s.f20834b;
                    long j3 = this.f20845f;
                    if (a + j2 >= j3) {
                        long j4 = this.f20843d;
                        if (a < j3 + j4 + j2) {
                            long j5 = this.f20846g;
                            long j6 = this.f20844e + 1;
                            this.f20844e = j6;
                            j = j5 + (j6 * j4);
                            this.f20845f = a;
                            this.f20842c.replace(AbstractC6214c.this.mo450a(this, j - a, TimeUnit.NANOSECONDS));
                        }
                    }
                    long j7 = this.f20843d;
                    long j8 = a + j7;
                    long j9 = this.f20844e + 1;
                    this.f20844e = j9;
                    this.f20846g = j8 - (j7 * j9);
                    j = j8;
                    this.f20845f = a;
                    this.f20842c.replace(AbstractC6214c.this.mo450a(this, j - a, TimeUnit.NANOSECONDS));
                }
            }
        }

        /* renamed from: a */
        public Disposable mo464a(Runnable runnable) {
            return mo450a(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: a */
        public abstract Disposable mo450a(Runnable runnable, long j, TimeUnit timeUnit);

        /* renamed from: a */
        public Disposable m463a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable a = RxJavaPlugins.m590a(runnable);
            long nanos = timeUnit.toNanos(j2);
            long a2 = m462a(TimeUnit.NANOSECONDS);
            Disposable a3 = mo450a(new RunnableC6215a(a2 + timeUnit.toNanos(j), a, a2, sequentialDisposable2, nanos), j, timeUnit);
            if (a3 == EmptyDisposable.INSTANCE) {
                return a3;
            }
            sequentialDisposable.replace(a3);
            return sequentialDisposable2;
        }

        /* renamed from: a */
        public long m462a(TimeUnit timeUnit) {
            return AbstractC6211s.m465a(timeUnit);
        }
    }

    /* renamed from: a */
    public static long m465a(TimeUnit timeUnit) {
        if (!f20833a) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
        return timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    /* renamed from: a */
    public abstract AbstractC6214c mo452a();

    /* renamed from: a */
    public Disposable mo467a(Runnable runnable) {
        return mo451a(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: a */
    public Disposable mo451a(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC6214c a = mo452a();
        RunnableC6212a aVar = new RunnableC6212a(RxJavaPlugins.m590a(runnable), a);
        a.mo450a(aVar, j, timeUnit);
        return aVar;
    }

    /* renamed from: a */
    public Disposable mo466a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        AbstractC6214c a = mo452a();
        RunnableC6213b bVar = new RunnableC6213b(RxJavaPlugins.m590a(runnable), a);
        Disposable a2 = a.m463a(bVar, j, j2, timeUnit);
        return a2 == EmptyDisposable.INSTANCE ? a2 : bVar;
    }
}
