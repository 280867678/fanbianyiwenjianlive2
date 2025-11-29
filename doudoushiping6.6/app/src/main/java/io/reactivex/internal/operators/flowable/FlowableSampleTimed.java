package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableSampleTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f56972c;

    /* renamed from: d */
    final TimeUnit f56973d;

    /* renamed from: e */
    final AbstractC17743ah f56974e;

    /* renamed from: f */
    final boolean f56975f;

    public FlowableSampleTimed(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        super(jVar);
        this.f56972c = j;
        this.f56973d = timeUnit;
        this.f56974e = ahVar;
        this.f56975f = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        C18583e eVar = new C18583e(cVar);
        if (this.f56975f) {
            this.f57088b.m16385a((AbstractC18541o) new SampleTimedEmitLast(eVar, this.f56972c, this.f56973d, this.f56974e));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new SampleTimedNoLast(eVar, this.f56972c, this.f56973d, this.f56974e));
        }
    }

    /* loaded from: classes.dex */
    static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = -3517602651313910099L;
        final AbstractC20360c<? super T> actual;
        final long period;

        /* renamed from: s */
        AbstractC20361d f56976s;
        final AbstractC17743ah scheduler;
        final TimeUnit unit;
        final AtomicLong requested = new AtomicLong();
        final SequentialDisposable timer = new SequentialDisposable();

        abstract void complete();

        SampleTimedSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.actual = cVar;
            this.period = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56976s, dVar)) {
                this.f56976s = dVar;
                this.actual.onSubscribe(this);
                SequentialDisposable sequentialDisposable = this.timer;
                AbstractC17743ah ahVar = this.scheduler;
                long j = this.period;
                sequentialDisposable.replace(ahVar.mo16614a(this, j, j, this.unit));
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            cancelTimer();
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            cancelTimer();
            complete();
        }

        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            cancelTimer();
            this.f56976s.cancel();
        }

        void emit() {
            T andSet = getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (this.requested.get() != 0) {
                this.actual.onNext(andSet);
                C18521b.m16574c(this.requested, 1L);
                return;
            }
            cancel();
            this.actual.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }
    }

    /* loaded from: classes.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        SampleTimedNoLast(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(cVar, j, timeUnit, ahVar);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        void complete() {
            this.actual.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip = new AtomicInteger(1);

        SampleTimedEmitLast(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(cVar, j, timeUnit, ahVar);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        void complete() {
            emit();
            if (this.wip.decrementAndGet() == 0) {
                this.actual.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.actual.onComplete();
                }
            }
        }
    }
}
