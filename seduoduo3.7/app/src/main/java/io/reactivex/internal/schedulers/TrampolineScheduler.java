package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class TrampolineScheduler extends Scheduler {

    /* renamed from: b */
    public static final TrampolineScheduler f39712b = new TrampolineScheduler();

    /* loaded from: classes2.dex */
    static final class SleepingRunnable implements Runnable {

        /* renamed from: a */
        public final Runnable f39713a;

        /* renamed from: b */
        public final TrampolineWorker f39714b;

        /* renamed from: c */
        public final long f39715c;

        public SleepingRunnable(Runnable runnable, TrampolineWorker trampolineWorker, long j) {
            this.f39713a = runnable;
            this.f39714b = trampolineWorker;
            this.f39715c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f39714b.f39723d) {
                long a = this.f39714b.mo4523a(TimeUnit.MILLISECONDS);
                long j = this.f39715c;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        RxJavaPlugins.m4582b(e);
                        return;
                    }
                }
                if (!this.f39714b.f39723d) {
                    this.f39713a.run();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimedRunnable implements Comparable<TimedRunnable> {

        /* renamed from: a */
        public final Runnable f39716a;

        /* renamed from: b */
        public final long f39717b;

        /* renamed from: c */
        public final int f39718c;

        /* renamed from: d */
        public volatile boolean f39719d;

        public TimedRunnable(Runnable runnable, Long l, int i) {
            this.f39716a = runnable;
            this.f39717b = l.longValue();
            this.f39718c = i;
        }

        /* renamed from: a */
        public int compareTo(TimedRunnable timedRunnable) {
            int a = ObjectHelper.m5575a(this.f39717b, timedRunnable.f39717b);
            return a == 0 ? ObjectHelper.m5577a(this.f39718c, timedRunnable.f39718c) : a;
        }
    }

    /* loaded from: classes2.dex */
    static final class TrampolineWorker extends Scheduler.Worker implements Disposable {

        /* renamed from: a */
        public final PriorityBlockingQueue<TimedRunnable> f39720a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        public final AtomicInteger f39721b = new AtomicInteger();

        /* renamed from: c */
        public final AtomicInteger f39722c = new AtomicInteger();

        /* renamed from: d */
        public volatile boolean f39723d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class AppendToQueueTask implements Runnable {

            /* renamed from: a */
            public final TimedRunnable f39724a;

            public AppendToQueueTask(TimedRunnable timedRunnable) {
                this.f39724a = timedRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                TimedRunnable timedRunnable = this.f39724a;
                timedRunnable.f39719d = true;
                TrampolineWorker.this.f39720a.remove(timedRunnable);
            }
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            return m4747a(runnable, mo4523a(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39723d;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            long a = mo4523a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m4747a(new SleepingRunnable(runnable, this, a), a);
        }

        /* renamed from: a */
        public Disposable m4747a(Runnable runnable, long j) {
            if (this.f39723d) {
                return EmptyDisposable.INSTANCE;
            }
            TimedRunnable timedRunnable = new TimedRunnable(runnable, Long.valueOf(j), this.f39722c.incrementAndGet());
            this.f39720a.add(timedRunnable);
            if (this.f39721b.getAndIncrement() != 0) {
                return Disposables.m5640a(new AppendToQueueTask(timedRunnable));
            }
            int i = 1;
            while (!this.f39723d) {
                TimedRunnable poll = this.f39720a.poll();
                if (poll == null) {
                    i = this.f39721b.addAndGet(-i);
                    if (i == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!poll.f39719d) {
                    poll.f39716a.run();
                }
            }
            this.f39720a.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39723d = true;
        }
    }

    /* renamed from: c */
    public static TrampolineScheduler m4749c() {
        return f39712b;
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4751a(@NonNull Runnable runnable) {
        RxJavaPlugins.m4587a(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new TrampolineWorker();
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            RxJavaPlugins.m4587a(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.m4582b(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
