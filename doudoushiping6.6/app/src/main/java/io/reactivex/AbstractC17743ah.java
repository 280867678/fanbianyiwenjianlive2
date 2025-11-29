package io.reactivex;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.C18492g;
import io.reactivex.internal.schedulers.SchedulerWhen;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.AbstractC17799a;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.ah */
/* loaded from: classes3.dex */
public abstract class AbstractC17743ah {

    /* renamed from: a */
    static final long f56377a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    @AbstractC17758e
    /* renamed from: b */
    public abstract AbstractC17746c mo16608b();

    /* renamed from: c */
    public void mo16612c() {
    }

    /* renamed from: d */
    public void mo16611d() {
    }

    /* renamed from: a */
    public static long m17305a() {
        return f56377a;
    }

    /* renamed from: a */
    public long mo17008a(@AbstractC17758e TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16610a(@AbstractC17758e Runnable runnable) {
        return mo16609a(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
        AbstractC17746c b = mo16608b();
        RunnableC17744a aVar = new RunnableC17744a(C17793a.m17091a(runnable), b);
        b.mo16603a(aVar, j, timeUnit);
        return aVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16614a(@AbstractC17758e Runnable runnable, long j, long j2, @AbstractC17758e TimeUnit timeUnit) {
        AbstractC17746c b = mo16608b();
        RunnableC17745b bVar = new RunnableC17745b(C17793a.m17091a(runnable), b);
        AbstractC17789b a = b.mo16638a(bVar, j, j2, timeUnit);
        return a == EmptyDisposable.INSTANCE ? a : bVar;
    }

    @AbstractC17758e
    /* renamed from: a */
    public <S extends AbstractC17743ah & AbstractC17789b> S m17304a(@AbstractC17758e AbstractC17774h<AbstractC18536j<AbstractC18536j<AbstractC17725a>>, AbstractC17725a> hVar) {
        return new SchedulerWhen(hVar, this);
    }

    /* renamed from: io.reactivex.ah$c */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC17746c implements AbstractC17789b {
        @AbstractC17758e
        /* renamed from: a */
        public abstract AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit);

        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            return mo16603a(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16638a(@AbstractC17758e Runnable runnable, long j, long j2, @AbstractC17758e TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable a = C17793a.m17091a(runnable);
            long nanos = timeUnit.toNanos(j2);
            long a2 = mo17005a(TimeUnit.NANOSECONDS);
            AbstractC17789b a3 = mo16603a(new RunnableC17747a(a2 + timeUnit.toNanos(j), a, a2, sequentialDisposable2, nanos), j, timeUnit);
            if (a3 == EmptyDisposable.INSTANCE) {
                return a3;
            }
            sequentialDisposable.replace(a3);
            return sequentialDisposable2;
        }

        /* renamed from: a */
        public long mo17005a(@AbstractC17758e TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.ah$c$a */
        /* loaded from: classes3.dex */
        public final class RunnableC17747a implements AbstractC17799a, Runnable {
            @AbstractC17758e

            /* renamed from: a */
            final Runnable f56384a;
            @AbstractC17758e

            /* renamed from: b */
            final SequentialDisposable f56385b;

            /* renamed from: c */
            final long f56386c;

            /* renamed from: d */
            long f56387d;

            /* renamed from: e */
            long f56388e;

            /* renamed from: f */
            long f56389f;

            RunnableC17747a(long j, Runnable runnable, @AbstractC17758e long j2, SequentialDisposable sequentialDisposable, @AbstractC17758e long j3) {
                this.f56384a = runnable;
                this.f56385b = sequentialDisposable;
                this.f56386c = j3;
                this.f56388e = j2;
                this.f56389f = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.f56384a.run();
                if (!this.f56385b.isDisposed()) {
                    long a = AbstractC17746c.this.mo17005a(TimeUnit.NANOSECONDS);
                    long j2 = this.f56388e;
                    if (AbstractC17743ah.f56377a + a < j2 || a >= j2 + this.f56386c + AbstractC17743ah.f56377a) {
                        long j3 = this.f56386c;
                        long j4 = a + j3;
                        long j5 = this.f56387d + 1;
                        this.f56387d = j5;
                        this.f56389f = j4 - (j3 * j5);
                        j = j4;
                    } else {
                        long j6 = this.f56389f;
                        long j7 = this.f56387d + 1;
                        this.f56387d = j7;
                        j = j6 + (j7 * this.f56386c);
                    }
                    this.f56388e = a;
                    this.f56385b.replace(AbstractC17746c.this.mo16603a(this, j - a, TimeUnit.NANOSECONDS));
                }
            }

            @Override // io.reactivex.p471f.AbstractC17799a
            public Runnable getWrappedRunnable() {
                return this.f56384a;
            }
        }
    }

    /* renamed from: io.reactivex.ah$b */
    /* loaded from: classes3.dex */
    static final class RunnableC17745b implements AbstractC17789b, AbstractC17799a, Runnable {
        @AbstractC17758e

        /* renamed from: a */
        final Runnable f56381a;
        @AbstractC17758e

        /* renamed from: b */
        final AbstractC17746c f56382b;

        /* renamed from: c */
        volatile boolean f56383c;

        RunnableC17745b(@AbstractC17758e Runnable runnable, @AbstractC17758e AbstractC17746c cVar) {
            this.f56381a = runnable;
            this.f56382b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f56383c) {
                try {
                    this.f56381a.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56382b.dispose();
                    throw ExceptionHelper.m16589a(th);
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56383c = true;
            this.f56382b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56383c;
        }

        @Override // io.reactivex.p471f.AbstractC17799a
        public Runnable getWrappedRunnable() {
            return this.f56381a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.ah$a */
    /* loaded from: classes3.dex */
    public static final class RunnableC17744a implements AbstractC17789b, AbstractC17799a, Runnable {
        @AbstractC17758e

        /* renamed from: a */
        final Runnable f56378a;
        @AbstractC17758e

        /* renamed from: b */
        final AbstractC17746c f56379b;
        @AbstractC17759f

        /* renamed from: c */
        Thread f56380c;

        RunnableC17744a(@AbstractC17758e Runnable runnable, @AbstractC17758e AbstractC17746c cVar) {
            this.f56378a = runnable;
            this.f56379b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56380c = Thread.currentThread();
            try {
                this.f56378a.run();
            } finally {
                dispose();
                this.f56380c = null;
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.f56380c == Thread.currentThread()) {
                AbstractC17746c cVar = this.f56379b;
                if (cVar instanceof C18492g) {
                    ((C18492g) cVar).m16625b();
                    return;
                }
            }
            this.f56379b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56379b.isDisposed();
        }

        @Override // io.reactivex.p471f.AbstractC17799a
        public Runnable getWrappedRunnable() {
            return this.f56378a;
        }
    }
}
