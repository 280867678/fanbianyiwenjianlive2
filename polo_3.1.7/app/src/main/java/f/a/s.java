package f.a;

import f.a.b0.g.e;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;

/* compiled from: Scheduler.java */
/* loaded from: classes2.dex */
public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f14553a = Boolean.getBoolean("rx2.scheduler.use-nanotime");

    /* renamed from: b  reason: collision with root package name */
    public static final long f14554b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements f.a.y.b, Runnable, f.a.f0.a {

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f14555b;

        /* renamed from: c  reason: collision with root package name */
        public final c f14556c;

        /* renamed from: d  reason: collision with root package name */
        public Thread f14557d;

        public a(Runnable runnable, c cVar) {
            this.f14555b = runnable;
            this.f14556c = cVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            if (this.f14557d == Thread.currentThread()) {
                c cVar = this.f14556c;
                if (cVar instanceof e) {
                    ((e) cVar).a();
                    return;
                }
            }
            this.f14556c.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14556c.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14557d = Thread.currentThread();
            try {
                this.f14555b.run();
            } finally {
                dispose();
                this.f14557d = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements f.a.y.b, Runnable, f.a.f0.a {

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f14558b;

        /* renamed from: c  reason: collision with root package name */
        public final c f14559c;

        /* renamed from: d  reason: collision with root package name */
        public volatile boolean f14560d;

        public b(Runnable runnable, c cVar) {
            this.f14558b = runnable;
            this.f14559c = cVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14560d = true;
            this.f14559c.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14560d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f14560d) {
                try {
                    this.f14558b.run();
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    this.f14559c.dispose();
                    throw ExceptionHelper.b(th);
                }
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static abstract class c implements f.a.y.b {

        /* compiled from: Scheduler.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable, f.a.f0.a {

            /* renamed from: b  reason: collision with root package name */
            public final Runnable f14561b;

            /* renamed from: c  reason: collision with root package name */
            public final SequentialDisposable f14562c;

            /* renamed from: d  reason: collision with root package name */
            public final long f14563d;

            /* renamed from: e  reason: collision with root package name */
            public long f14564e;

            /* renamed from: f  reason: collision with root package name */
            public long f14565f;

            /* renamed from: g  reason: collision with root package name */
            public long f14566g;

            public a(long j, Runnable runnable, long j2, SequentialDisposable sequentialDisposable, long j3) {
                this.f14561b = runnable;
                this.f14562c = sequentialDisposable;
                this.f14563d = j3;
                this.f14565f = j2;
                this.f14566g = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.f14561b.run();
                if (!this.f14562c.isDisposed()) {
                    long a2 = c.this.a(TimeUnit.NANOSECONDS);
                    long j2 = s.f14554b;
                    long j3 = this.f14565f;
                    if (a2 + j2 >= j3) {
                        long j4 = this.f14563d;
                        if (a2 < j3 + j4 + j2) {
                            long j5 = this.f14566g;
                            long j6 = this.f14564e + 1;
                            this.f14564e = j6;
                            j = j5 + (j6 * j4);
                            this.f14565f = a2;
                            this.f14562c.replace(c.this.a(this, j - a2, TimeUnit.NANOSECONDS));
                        }
                    }
                    long j7 = this.f14563d;
                    long j8 = a2 + j7;
                    long j9 = this.f14564e + 1;
                    this.f14564e = j9;
                    this.f14566g = j8 - (j7 * j9);
                    j = j8;
                    this.f14565f = a2;
                    this.f14562c.replace(c.this.a(this, j - a2, TimeUnit.NANOSECONDS));
                }
            }
        }

        public f.a.y.b a(Runnable runnable) {
            return a(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit);

        public f.a.y.b a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable a2 = f.a.e0.a.a(runnable);
            long nanos = timeUnit.toNanos(j2);
            long a3 = a(TimeUnit.NANOSECONDS);
            f.a.y.b a4 = a(new a(a3 + timeUnit.toNanos(j), a2, a3, sequentialDisposable2, nanos), j, timeUnit);
            if (a4 == EmptyDisposable.INSTANCE) {
                return a4;
            }
            sequentialDisposable.replace(a4);
            return sequentialDisposable2;
        }

        public long a(TimeUnit timeUnit) {
            return s.a(timeUnit);
        }
    }

    public static long a(TimeUnit timeUnit) {
        if (!f14553a) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
        return timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract c a();

    public f.a.y.b a(Runnable runnable) {
        return a(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public f.a.y.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        c a2 = a();
        a aVar = new a(f.a.e0.a.a(runnable), a2);
        a2.a(aVar, j, timeUnit);
        return aVar;
    }

    public f.a.y.b a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c a2 = a();
        b bVar = new b(f.a.e0.a.a(runnable), a2);
        f.a.y.b a3 = a2.a(bVar, j, j2, timeUnit);
        return a3 == EmptyDisposable.INSTANCE ? a3 : bVar;
    }
}
