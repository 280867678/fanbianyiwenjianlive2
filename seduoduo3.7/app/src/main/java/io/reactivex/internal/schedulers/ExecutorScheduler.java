package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ExecutorScheduler extends Scheduler {

    /* renamed from: b */
    public static final Scheduler f39625b = Schedulers.m4528c();

    /* renamed from: c */
    public final boolean f39626c;
    @NonNull

    /* renamed from: d */
    public final Executor f39627d;

    /* loaded from: classes2.dex */
    final class DelayedDispose implements Runnable {

        /* renamed from: a */
        public final DelayedRunnable f39628a;

        public DelayedDispose(DelayedRunnable delayedRunnable) {
            this.f39628a = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedRunnable delayedRunnable = this.f39628a;
            delayedRunnable.f39630b.m5600a(ExecutorScheduler.this.mo4751a(delayedRunnable));
        }
    }

    /* loaded from: classes2.dex */
    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable, SchedulerRunnableIntrospection {

        /* renamed from: a */
        public final SequentialDisposable f39629a = new SequentialDisposable();

        /* renamed from: b */
        public final SequentialDisposable f39630b = new SequentialDisposable();

        public DelayedRunnable(Runnable runnable) {
            super(runnable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (getAndSet(null) != null) {
                this.f39629a.mo124a();
                this.f39630b.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    lazySet(null);
                    this.f39629a.lazySet(DisposableHelper.DISPOSED);
                    this.f39630b.lazySet(DisposableHelper.DISPOSED);
                }
            }
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4751a(@NonNull Runnable runnable) {
        Runnable a = RxJavaPlugins.m4587a(runnable);
        try {
            if (this.f39627d instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(a);
                scheduledDirectTask.m4785a(((ExecutorService) this.f39627d).submit(scheduledDirectTask));
                return scheduledDirectTask;
            } else if (this.f39626c) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(a, null);
                this.f39627d.execute(interruptibleRunnable);
                return interruptibleRunnable;
            } else {
                ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(a);
                this.f39627d.execute(booleanRunnable);
                return booleanRunnable;
            }
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m4582b(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new ExecutorWorker(this.f39627d, this.f39626c);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable a = RxJavaPlugins.m4587a(runnable);
        if (this.f39627d instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(a);
                scheduledDirectTask.m4785a(((ScheduledExecutorService) this.f39627d).schedule(scheduledDirectTask, j, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.m4582b(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            DelayedRunnable delayedRunnable = new DelayedRunnable(a);
            delayedRunnable.f39629a.m5600a(f39625b.mo4750a(new DelayedDispose(delayedRunnable), j, timeUnit));
            return delayedRunnable;
        }
    }

    /* loaded from: classes2.dex */
    public static final class ExecutorWorker extends Scheduler.Worker implements Runnable {

        /* renamed from: a */
        public final boolean f39631a;

        /* renamed from: b */
        public final Executor f39632b;

        /* renamed from: d */
        public volatile boolean f39634d;

        /* renamed from: e */
        public final AtomicInteger f39635e = new AtomicInteger();

        /* renamed from: f */
        public final CompositeDisposable f39636f = new CompositeDisposable();

        /* renamed from: c */
        public final MpscLinkedQueue<Runnable> f39633c = new MpscLinkedQueue<>();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable {

            /* renamed from: a */
            public final Runnable f39637a;

            public BooleanRunnable(Runnable runnable) {
                this.f39637a = runnable;
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!get()) {
                    try {
                        this.f39637a.run();
                    } finally {
                        lazySet(true);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable {

            /* renamed from: a */
            public final Runnable f39638a;

            /* renamed from: b */
            public final DisposableContainer f39639b;

            /* renamed from: c */
            public volatile Thread f39640c;

            public InterruptibleRunnable(Runnable runnable, DisposableContainer disposableContainer) {
                this.f39638a = runnable;
                this.f39639b = disposableContainer;
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                while (true) {
                    int i = get();
                    if (i < 2) {
                        if (i == 0) {
                            if (compareAndSet(0, 4)) {
                                m4780b();
                                return;
                            }
                        } else if (compareAndSet(1, 3)) {
                            Thread thread = this.f39640c;
                            if (thread != null) {
                                thread.interrupt();
                                this.f39640c = null;
                            }
                            set(4);
                            m4780b();
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }

            /* renamed from: b */
            public void m4780b() {
                DisposableContainer disposableContainer = this.f39639b;
                if (disposableContainer != null) {
                    disposableContainer.mo5601c(this);
                }
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f39640c = Thread.currentThread();
                    if (compareAndSet(0, 1)) {
                        try {
                            this.f39638a.run();
                            this.f39640c = null;
                            if (compareAndSet(1, 2)) {
                                m4780b();
                                return;
                            }
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        } catch (Throwable th) {
                            this.f39640c = null;
                            if (!compareAndSet(1, 2)) {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            } else {
                                m4780b();
                            }
                            throw th;
                        }
                    } else {
                        this.f39640c = null;
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        final class SequentialDispose implements Runnable {

            /* renamed from: a */
            public final SequentialDisposable f39641a;

            /* renamed from: b */
            public final Runnable f39642b;

            public SequentialDispose(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f39641a = sequentialDisposable;
                this.f39642b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f39641a.m5600a(ExecutorWorker.this.mo4525a(this.f39642b));
            }
        }

        public ExecutorWorker(Executor executor, boolean z) {
            this.f39632b = executor;
            this.f39631a = z;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            Disposable disposable;
            if (this.f39634d) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable a = RxJavaPlugins.m4587a(runnable);
            if (this.f39631a) {
                disposable = new InterruptibleRunnable(a, this.f39636f);
                this.f39636f.mo5602b(disposable);
            } else {
                disposable = new BooleanRunnable(a);
            }
            this.f39633c.offer(disposable);
            if (this.f39635e.getAndIncrement() == 0) {
                try {
                    this.f39632b.execute(this);
                } catch (RejectedExecutionException e) {
                    this.f39634d = true;
                    this.f39633c.clear();
                    RxJavaPlugins.m4582b(e);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return disposable;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39634d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
            if (r3.f39634d == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
            r0.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
            r1 = r3.f39635e.addAndGet(-r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
            if (r1 != 0) goto L3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
                io.reactivex.internal.queue.MpscLinkedQueue<java.lang.Runnable> r0 = r3.f39633c
                r1 = 1
            L3:
                boolean r2 = r3.f39634d
                if (r2 == 0) goto Lb
                r0.clear()
                return
            Lb:
                java.lang.Object r2 = r0.poll()
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                if (r2 != 0) goto L25
                boolean r2 = r3.f39634d
                if (r2 == 0) goto L1b
                r0.clear()
                return
            L1b:
                java.util.concurrent.atomic.AtomicInteger r2 = r3.f39635e
                int r1 = -r1
                int r1 = r2.addAndGet(r1)
                if (r1 != 0) goto L3
                return
            L25:
                r2.run()
                boolean r2 = r3.f39634d
                if (r2 == 0) goto Lb
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ExecutorScheduler.ExecutorWorker.run():void");
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            if (j <= 0) {
                return mo4525a(runnable);
            }
            if (this.f39634d) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new SequentialDispose(sequentialDisposable2, RxJavaPlugins.m4587a(runnable)), this.f39636f);
            this.f39636f.mo5602b(scheduledRunnable);
            Executor executor = this.f39632b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.m4764a(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.f39634d = true;
                    RxJavaPlugins.m4582b(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.m4764a(new DisposeOnCancel(ExecutorScheduler.f39625b.mo4750a(scheduledRunnable, j, timeUnit)));
            }
            sequentialDisposable.m5600a(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f39634d) {
                this.f39634d = true;
                this.f39636f.mo124a();
                if (this.f39635e.getAndIncrement() == 0) {
                    this.f39633c.clear();
                }
            }
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4753a(@NonNull Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.f39627d instanceof ScheduledExecutorService)) {
            return super.mo4753a(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(RxJavaPlugins.m4587a(runnable));
            scheduledDirectPeriodicTask.m4785a(((ScheduledExecutorService) this.f39627d).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.m4582b(e);
            return EmptyDisposable.INSTANCE;
        }
    }
}
