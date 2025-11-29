package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.AbstractC17799a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ExecutorScheduler extends AbstractC17743ah {

    /* renamed from: c */
    static final AbstractC17743ah f58796c = C17800b.m17017e();
    @AbstractC17758e

    /* renamed from: b */
    final Executor f58797b;

    public ExecutorScheduler(@AbstractC17758e Executor executor) {
        this.f58797b = executor;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new ExecutorWorker(this.f58797b);
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16610a(@AbstractC17758e Runnable runnable) {
        Runnable a = C17793a.m17091a(runnable);
        try {
            if (this.f58797b instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(a);
                scheduledDirectTask.setFuture(((ExecutorService) this.f58797b).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(a);
            this.f58797b.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e) {
            C17793a.m17090a(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable a = C17793a.m17091a(runnable);
        if (this.f58797b instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(a);
                scheduledDirectTask.setFuture(((ScheduledExecutorService) this.f58797b).schedule(scheduledDirectTask, j, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e) {
                C17793a.m17090a(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            DelayedRunnable delayedRunnable = new DelayedRunnable(a);
            delayedRunnable.timed.replace(f58796c.mo16609a(new RunnableC18472a(delayedRunnable), j, timeUnit));
            return delayedRunnable;
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16614a(@AbstractC17758e Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.f58797b instanceof ScheduledExecutorService)) {
            return super.mo16614a(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(C17793a.m17091a(runnable));
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.f58797b).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e) {
            C17793a.m17090a(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* loaded from: classes.dex */
    public static final class ExecutorWorker extends AbstractC17743ah.AbstractC17746c implements Runnable {

        /* renamed from: a */
        final Executor f58798a;

        /* renamed from: c */
        volatile boolean f58800c;

        /* renamed from: d */
        final AtomicInteger f58801d = new AtomicInteger();

        /* renamed from: e */
        final C17788a f58802e = new C17788a();

        /* renamed from: b */
        final MpscLinkedQueue<Runnable> f58799b = new MpscLinkedQueue<>();

        public ExecutorWorker(Executor executor) {
            this.f58798a = executor;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            if (this.f58800c) {
                return EmptyDisposable.INSTANCE;
            }
            BooleanRunnable booleanRunnable = new BooleanRunnable(C17793a.m17091a(runnable));
            this.f58799b.offer(booleanRunnable);
            if (this.f58801d.getAndIncrement() == 0) {
                try {
                    this.f58798a.execute(this);
                } catch (RejectedExecutionException e) {
                    this.f58800c = true;
                    this.f58799b.clear();
                    C17793a.m17090a(e);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return booleanRunnable;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            if (j <= 0) {
                return mo16605a(runnable);
            }
            if (this.f58800c) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new RunnableC18471a(sequentialDisposable2, C17793a.m17091a(runnable)), this.f58802e);
            this.f58802e.mo16997a(scheduledRunnable);
            Executor executor = this.f58798a;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.f58800c = true;
                    C17793a.m17090a(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new FutureC18483b(ExecutorScheduler.f58796c.mo16609a(scheduledRunnable, j, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f58800c) {
                this.f58800c = true;
                this.f58802e.dispose();
                if (this.f58801d.getAndIncrement() == 0) {
                    this.f58799b.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58800c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
            if (r3.f58800c == false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
            r0.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
            r1 = r3.f58801d.addAndGet(-r1);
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
                io.reactivex.internal.queue.MpscLinkedQueue<java.lang.Runnable> r0 = r3.f58799b
                r1 = 1
            L3:
                boolean r2 = r3.f58800c
                if (r2 == 0) goto Lb
                r0.clear()
                return
            Lb:
                java.lang.Object r2 = r0.poll()
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                if (r2 != 0) goto L25
                boolean r2 = r3.f58800c
                if (r2 == 0) goto L1b
                r0.clear()
                return
            L1b:
                java.util.concurrent.atomic.AtomicInteger r2 = r3.f58801d
                int r1 = -r1
                int r1 = r2.addAndGet(r1)
                if (r1 != 0) goto L3
                return
            L25:
                r2.run()
                boolean r2 = r3.f58800c
                if (r2 == 0) goto Lb
                r0.clear()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.schedulers.ExecutorScheduler.ExecutorWorker.run():void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class BooleanRunnable extends AtomicBoolean implements AbstractC17789b, Runnable {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!get()) {
                    try {
                        this.actual.run();
                    } finally {
                        lazySet(true);
                    }
                }
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public boolean isDisposed() {
                return get();
            }
        }

        /* renamed from: io.reactivex.internal.schedulers.ExecutorScheduler$ExecutorWorker$a */
        /* loaded from: classes.dex */
        final class RunnableC18471a implements Runnable {

            /* renamed from: b */
            private final SequentialDisposable f58804b;

            /* renamed from: c */
            private final Runnable f58805c;

            RunnableC18471a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.f58804b = sequentialDisposable;
                this.f58805c = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f58804b.replace(ExecutorWorker.this.mo16605a(this.f58805c));
            }
        }
    }

    /* loaded from: classes.dex */
    static final class DelayedRunnable extends AtomicReference<Runnable> implements AbstractC17789b, AbstractC17799a, Runnable {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable timed = new SequentialDisposable();
        final SequentialDisposable direct = new SequentialDisposable();

        DelayedRunnable(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    lazySet(null);
                    this.timed.lazySet(DisposableHelper.DISPOSED);
                    this.direct.lazySet(DisposableHelper.DISPOSED);
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        @Override // io.reactivex.p471f.AbstractC17799a
        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : Functions.f56465b;
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.ExecutorScheduler$a */
    /* loaded from: classes.dex */
    final class RunnableC18472a implements Runnable {

        /* renamed from: b */
        private final DelayedRunnable f58807b;

        RunnableC18472a(DelayedRunnable delayedRunnable) {
            this.f58807b = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f58807b.direct.replace(ExecutorScheduler.this.mo16610a(this.f58807b));
        }
    }
}
