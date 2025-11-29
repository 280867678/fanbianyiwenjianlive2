package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ComputationScheduler extends Scheduler implements SchedulerMultiWorkerSupport {

    /* renamed from: f */
    public final ThreadFactory f39614f;

    /* renamed from: g */
    public final AtomicReference<FixedSchedulerPool> f39615g;

    /* renamed from: d */
    public static final int f39612d = m4784a(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: e */
    public static final PoolWorker f39613e = new PoolWorker(new RxThreadFactory("RxComputationShutdown"));

    /* renamed from: c */
    public static final RxThreadFactory f39611c = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);

    /* renamed from: b */
    public static final FixedSchedulerPool f39610b = new FixedSchedulerPool(0, f39611c);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class PoolWorker extends NewThreadWorker {
        public PoolWorker(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        f39613e.mo124a();
        f39610b.m4781b();
    }

    public ComputationScheduler() {
        this(f39611c);
    }

    /* renamed from: a */
    public static int m4784a(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
    /* renamed from: a */
    public void mo4763a(int i, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
        ObjectHelper.m5576a(i, "number > 0 required");
        this.f39615g.get().mo4763a(i, workerCallback);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new EventLoopWorker(this.f39615g.get().m4782a());
    }

    /* renamed from: c */
    public void m4783c() {
        FixedSchedulerPool fixedSchedulerPool = new FixedSchedulerPool(f39612d, this.f39614f);
        if (!this.f39615g.compareAndSet(f39610b, fixedSchedulerPool)) {
            fixedSchedulerPool.m4781b();
        }
    }

    public ComputationScheduler(ThreadFactory threadFactory) {
        this.f39614f = threadFactory;
        this.f39615g = new AtomicReference<>(f39610b);
        m4783c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EventLoopWorker extends Scheduler.Worker {

        /* renamed from: a */
        public final ListCompositeDisposable f39616a = new ListCompositeDisposable();

        /* renamed from: b */
        public final CompositeDisposable f39617b = new CompositeDisposable();

        /* renamed from: c */
        public final ListCompositeDisposable f39618c = new ListCompositeDisposable();

        /* renamed from: d */
        public final PoolWorker f39619d;

        /* renamed from: e */
        public volatile boolean f39620e;

        public EventLoopWorker(PoolWorker poolWorker) {
            this.f39619d = poolWorker;
            this.f39618c.mo5602b(this.f39616a);
            this.f39618c.mo5602b(this.f39617b);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f39620e) {
                this.f39620e = true;
                this.f39618c.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39620e;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            if (this.f39620e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f39619d.m4768a(runnable, 0L, TimeUnit.MILLISECONDS, this.f39616a);
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            if (this.f39620e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f39619d.m4768a(runnable, j, timeUnit, this.f39617b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class FixedSchedulerPool implements SchedulerMultiWorkerSupport {

        /* renamed from: a */
        public final int f39621a;

        /* renamed from: b */
        public final PoolWorker[] f39622b;

        /* renamed from: c */
        public long f39623c;

        public FixedSchedulerPool(int i, ThreadFactory threadFactory) {
            this.f39621a = i;
            this.f39622b = new PoolWorker[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f39622b[i2] = new PoolWorker(threadFactory);
            }
        }

        /* renamed from: a */
        public PoolWorker m4782a() {
            int i = this.f39621a;
            if (i == 0) {
                return ComputationScheduler.f39613e;
            }
            PoolWorker[] poolWorkerArr = this.f39622b;
            long j = this.f39623c;
            this.f39623c = 1 + j;
            return poolWorkerArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void m4781b() {
            for (PoolWorker poolWorker : this.f39622b) {
                poolWorker.mo124a();
            }
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
        /* renamed from: a */
        public void mo4763a(int i, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
            int i2 = this.f39621a;
            if (i2 == 0) {
                for (int i3 = 0; i3 < i; i3++) {
                    workerCallback.mo4762a(i3, ComputationScheduler.f39613e);
                }
                return;
            }
            int i4 = ((int) this.f39623c) % i2;
            for (int i5 = 0; i5 < i; i5++) {
                workerCallback.mo4762a(i5, new EventLoopWorker(this.f39622b[i4]));
                i4++;
                if (i4 == i2) {
                    i4 = 0;
                }
            }
            this.f39623c = i4;
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f39615g.get().m4782a().m4765b(runnable, j, timeUnit);
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4753a(@NonNull Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f39615g.get().m4782a().m4766b(runnable, j, j2, timeUnit);
    }
}
