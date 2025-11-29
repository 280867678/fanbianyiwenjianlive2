package io.reactivex.internal.schedulers;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Function;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class SchedulerWhen extends Scheduler implements Disposable {

    /* renamed from: b */
    public static final Disposable f39689b = new SubscribedDisposable();

    /* renamed from: c */
    public static final Disposable f39690c = Disposables.m5642a();

    /* renamed from: d */
    public final Scheduler f39691d;

    /* renamed from: e */
    public final FlowableProcessor<Flowable<Completable>> f39692e;

    /* renamed from: f */
    public Disposable f39693f;

    /* loaded from: classes2.dex */
    static final class CreateWorkerFunction implements Function<ScheduledAction, Completable> {

        /* renamed from: a */
        public final Scheduler.Worker f39694a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class WorkerCompletable extends Completable {

            /* renamed from: a */
            public final ScheduledAction f39695a;

            public WorkerCompletable(ScheduledAction scheduledAction) {
                this.f39695a = scheduledAction;
            }

            @Override // io.reactivex.Completable
            /* renamed from: b */
            public void mo4505b(CompletableObserver completableObserver) {
                completableObserver.mo4508a(this.f39695a);
                this.f39695a.m4755a(CreateWorkerFunction.this.f39694a, completableObserver);
            }
        }

        public CreateWorkerFunction(Scheduler.Worker worker) {
            this.f39694a = worker;
        }

        /* renamed from: a */
        public Completable apply(ScheduledAction scheduledAction) {
            return new WorkerCompletable(scheduledAction);
        }
    }

    /* loaded from: classes2.dex */
    static class DelayedAction extends ScheduledAction {

        /* renamed from: a */
        public final Runnable f39696a;

        /* renamed from: b */
        public final long f39697b;

        /* renamed from: c */
        public final TimeUnit f39698c;

        public DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.f39696a = runnable;
            this.f39697b = j;
            this.f39698c = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        /* renamed from: b */
        public Disposable mo4754b(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.mo4524a(new OnCompletedAction(this.f39696a, completableObserver), this.f39697b, this.f39698c);
        }
    }

    /* loaded from: classes2.dex */
    static class ImmediateAction extends ScheduledAction {

        /* renamed from: a */
        public final Runnable f39699a;

        public ImmediateAction(Runnable runnable) {
            this.f39699a = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        /* renamed from: b */
        public Disposable mo4754b(Scheduler.Worker worker, CompletableObserver completableObserver) {
            return worker.mo4525a(new OnCompletedAction(this.f39699a, completableObserver));
        }
    }

    /* loaded from: classes2.dex */
    static class OnCompletedAction implements Runnable {

        /* renamed from: a */
        public final CompletableObserver f39700a;

        /* renamed from: b */
        public final Runnable f39701b;

        public OnCompletedAction(Runnable runnable, CompletableObserver completableObserver) {
            this.f39701b = runnable;
            this.f39700a = completableObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f39701b.run();
            } finally {
                this.f39700a.mo4503c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscribedDisposable implements Disposable {
        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return false;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        this.f39693f.mo124a();
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        Scheduler.Worker b = this.f39691d.mo4526b();
        FlowableProcessor<T> k = UnicastProcessor.m4533l().m4564k();
        Flowable<Completable> a = k.m5742a((Function) new CreateWorkerFunction(b));
        QueueWorker queueWorker = new QueueWorker(k, b);
        this.f39692e.mo291a((FlowableProcessor<Flowable<Completable>>) a);
        return queueWorker;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39693f.mo123d();
    }

    /* loaded from: classes2.dex */
    static final class QueueWorker extends Scheduler.Worker {

        /* renamed from: a */
        public final AtomicBoolean f39702a = new AtomicBoolean();

        /* renamed from: b */
        public final FlowableProcessor<ScheduledAction> f39703b;

        /* renamed from: c */
        public final Scheduler.Worker f39704c;

        public QueueWorker(FlowableProcessor<ScheduledAction> flowableProcessor, Scheduler.Worker worker) {
            this.f39703b = flowableProcessor;
            this.f39704c = worker;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f39702a.compareAndSet(false, true)) {
                this.f39703b.mo288c();
                this.f39704c.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39702a.get();
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j, timeUnit);
            this.f39703b.mo291a((FlowableProcessor<ScheduledAction>) delayedAction);
            return delayedAction;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.f39703b.mo291a((FlowableProcessor<ScheduledAction>) immediateAction);
            return immediateAction;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class ScheduledAction extends AtomicReference<Disposable> implements Disposable {
        public ScheduledAction() {
            super(SchedulerWhen.f39689b);
        }

        /* renamed from: a */
        public void m4755a(Scheduler.Worker worker, CompletableObserver completableObserver) {
            Disposable disposable = get();
            if (disposable != SchedulerWhen.f39690c && disposable == SchedulerWhen.f39689b) {
                Disposable b = mo4754b(worker, completableObserver);
                if (!compareAndSet(SchedulerWhen.f39689b, b)) {
                    b.mo124a();
                }
            }
        }

        /* renamed from: b */
        public abstract Disposable mo4754b(Scheduler.Worker worker, CompletableObserver completableObserver);

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get().mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Disposable disposable;
            Disposable disposable2 = SchedulerWhen.f39690c;
            do {
                disposable = get();
                if (disposable == SchedulerWhen.f39690c) {
                    return;
                }
            } while (!compareAndSet(disposable, disposable2));
            if (disposable != SchedulerWhen.f39689b) {
                disposable.mo124a();
            }
        }
    }
}
