package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class TestScheduler extends Scheduler {

    /* renamed from: b */
    public final Queue<TimedRunnable> f40016b = new PriorityBlockingQueue(11);

    /* renamed from: c */
    public long f40017c;

    /* renamed from: d */
    public volatile long f40018d;

    /* loaded from: classes2.dex */
    final class TestWorker extends Scheduler.Worker {

        /* renamed from: a */
        public volatile boolean f40019a;

        /* loaded from: classes2.dex */
        final class QueueRemove implements Runnable {

            /* renamed from: a */
            public final TimedRunnable f40020a;

            public QueueRemove(TimedRunnable timedRunnable) {
                this.f40020a = timedRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                TestScheduler.this.f40016b.remove(this.f40020a);
            }
        }

        public TestWorker() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f40019a = true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f40019a;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            if (this.f40019a) {
                return EmptyDisposable.INSTANCE;
            }
            long nanos = TestScheduler.this.f40018d + timeUnit.toNanos(j);
            TestScheduler testScheduler = TestScheduler.this;
            long j2 = testScheduler.f40017c;
            testScheduler.f40017c = 1 + j2;
            TimedRunnable timedRunnable = new TimedRunnable(this, nanos, runnable, j2);
            TestScheduler.this.f40016b.add(timedRunnable);
            return Disposables.m5640a(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            if (this.f40019a) {
                return EmptyDisposable.INSTANCE;
            }
            TestScheduler testScheduler = TestScheduler.this;
            long j = testScheduler.f40017c;
            testScheduler.f40017c = 1 + j;
            TimedRunnable timedRunnable = new TimedRunnable(this, 0L, runnable, j);
            TestScheduler.this.f40016b.add(timedRunnable);
            return Disposables.m5640a(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.Scheduler.Worker
        /* renamed from: a */
        public long mo4523a(@NonNull TimeUnit timeUnit) {
            return TestScheduler.this.mo4527a(timeUnit);
        }
    }

    /* loaded from: classes2.dex */
    static final class TimedRunnable implements Comparable<TimedRunnable> {

        /* renamed from: a */
        public final long f40021a;

        /* renamed from: b */
        public final Runnable f40022b;

        /* renamed from: c */
        public final TestWorker f40023c;

        /* renamed from: d */
        public final long f40024d;

        public TimedRunnable(TestWorker testWorker, long j, Runnable runnable, long j2) {
            this.f40021a = j;
            this.f40022b = runnable;
            this.f40023c = testWorker;
            this.f40024d = j2;
        }

        /* renamed from: a */
        public int compareTo(TimedRunnable timedRunnable) {
            long j = this.f40021a;
            long j2 = timedRunnable.f40021a;
            if (j == j2) {
                return ObjectHelper.m5575a(this.f40024d, timedRunnable.f40024d);
            }
            return ObjectHelper.m5575a(j, j2);
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.f40021a), this.f40022b.toString());
        }
    }

    @Override // io.reactivex.Scheduler
    /* renamed from: a */
    public long mo4527a(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.f40018d, TimeUnit.NANOSECONDS);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new TestWorker();
    }
}
