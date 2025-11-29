package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.schedulers.NewThreadWorker;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class Scheduler {

    /* renamed from: a */
    public static final long f35522a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DisposeTask implements Disposable, Runnable, SchedulerRunnableIntrospection {
        @NonNull

        /* renamed from: a */
        public final Runnable f35523a;
        @NonNull

        /* renamed from: b */
        public final Worker f35524b;
        @Nullable

        /* renamed from: c */
        public Thread f35525c;

        public DisposeTask(@NonNull Runnable runnable, @NonNull Worker worker) {
            this.f35523a = runnable;
            this.f35524b = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f35525c == Thread.currentThread()) {
                Worker worker = this.f35524b;
                if (worker instanceof NewThreadWorker) {
                    ((NewThreadWorker) worker).m4767b();
                    return;
                }
            }
            this.f35524b.mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35524b.mo123d();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35525c = Thread.currentThread();
            try {
                this.f35523a.run();
            } finally {
                mo124a();
                this.f35525c = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class PeriodicDirectTask implements Disposable, Runnable, SchedulerRunnableIntrospection {
        @NonNull

        /* renamed from: a */
        public final Runnable f35526a;
        @NonNull

        /* renamed from: b */
        public final Worker f35527b;

        /* renamed from: c */
        public volatile boolean f35528c;

        public PeriodicDirectTask(@NonNull Runnable runnable, @NonNull Worker worker) {
            this.f35526a = runnable;
            this.f35527b = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35528c = true;
            this.f35527b.mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35528c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f35528c) {
                try {
                    this.f35526a.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35527b.mo124a();
                    throw ExceptionHelper.m4673b(th);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class Worker implements Disposable {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class PeriodicTask implements Runnable, SchedulerRunnableIntrospection {
            @NonNull

            /* renamed from: a */
            public final Runnable f35529a;
            @NonNull

            /* renamed from: b */
            public final SequentialDisposable f35530b;

            /* renamed from: c */
            public final long f35531c;

            /* renamed from: d */
            public long f35532d;

            /* renamed from: e */
            public long f35533e;

            /* renamed from: f */
            public long f35534f;

            public PeriodicTask(long j, @NonNull Runnable runnable, long j2, @NonNull SequentialDisposable sequentialDisposable, long j3) {
                this.f35529a = runnable;
                this.f35530b = sequentialDisposable;
                this.f35531c = j3;
                this.f35533e = j2;
                this.f35534f = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.f35529a.run();
                if (!this.f35530b.mo123d()) {
                    long a = Worker.this.mo4523a(TimeUnit.NANOSECONDS);
                    long j2 = Scheduler.f35522a;
                    long j3 = this.f35533e;
                    if (a + j2 >= j3) {
                        long j4 = this.f35531c;
                        if (a < j3 + j4 + j2) {
                            long j5 = this.f35534f;
                            long j6 = this.f35532d + 1;
                            this.f35532d = j6;
                            j = j5 + (j6 * j4);
                            this.f35533e = a;
                            this.f35530b.m5600a(Worker.this.mo4524a(this, j - a, TimeUnit.NANOSECONDS));
                        }
                    }
                    long j7 = this.f35531c;
                    long j8 = a + j7;
                    long j9 = this.f35532d + 1;
                    this.f35532d = j9;
                    this.f35534f = j8 - (j7 * j9);
                    j = j8;
                    this.f35533e = a;
                    this.f35530b.m5600a(Worker.this.mo4524a(this, j - a, TimeUnit.NANOSECONDS));
                }
            }
        }

        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            return mo4524a(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @NonNull
        /* renamed from: a */
        public abstract Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit);

        @NonNull
        /* renamed from: a */
        public Disposable mo4779a(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            Runnable a = RxJavaPlugins.m4587a(runnable);
            long nanos = timeUnit.toNanos(j2);
            long a2 = mo4523a(TimeUnit.NANOSECONDS);
            Disposable a3 = mo4524a(new PeriodicTask(a2 + timeUnit.toNanos(j), a, a2, sequentialDisposable2, nanos), j, timeUnit);
            if (a3 == EmptyDisposable.INSTANCE) {
                return a3;
            }
            sequentialDisposable.m5600a(a3);
            return sequentialDisposable2;
        }

        /* renamed from: a */
        public long mo4523a(@NonNull TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    public long mo4527a(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @NonNull
    /* renamed from: b */
    public abstract Worker mo4526b();

    @NonNull
    /* renamed from: a */
    public Disposable mo4751a(@NonNull Runnable runnable) {
        return mo4750a(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
        Worker b = mo4526b();
        DisposeTask disposeTask = new DisposeTask(RxJavaPlugins.m4587a(runnable), b);
        b.mo4524a(disposeTask, j, timeUnit);
        return disposeTask;
    }

    @NonNull
    /* renamed from: a */
    public Disposable mo4753a(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
        Worker b = mo4526b();
        PeriodicDirectTask periodicDirectTask = new PeriodicDirectTask(RxJavaPlugins.m4587a(runnable), b);
        Disposable a = b.mo4779a(periodicDirectTask, j, j2, timeUnit);
        return a == EmptyDisposable.INSTANCE ? a : periodicDirectTask;
    }
}
