package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSampleTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57927b;

    /* renamed from: c */
    final TimeUnit f57928c;

    /* renamed from: d */
    final AbstractC17743ah f57929d;

    /* renamed from: e */
    final boolean f57930e;

    public ObservableSampleTimed(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        super(aeVar);
        this.f57927b = j;
        this.f57928c = timeUnit;
        this.f57929d = ahVar;
        this.f57930e = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18560l lVar = new C18560l(agVar);
        if (this.f57930e) {
            this.f58049a.subscribe(new SampleTimedEmitLast(lVar, this.f57927b, this.f57928c, this.f57929d));
        } else {
            this.f58049a.subscribe(new SampleTimedNoLast(lVar, this.f57927b, this.f57928c, this.f57929d));
        }
    }

    /* loaded from: classes.dex */
    static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements AbstractC17742ag<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        final AbstractC17742ag<? super T> actual;
        final long period;

        /* renamed from: s */
        AbstractC17789b f57931s;
        final AbstractC17743ah scheduler;
        final AtomicReference<AbstractC17789b> timer = new AtomicReference<>();
        final TimeUnit unit;

        abstract void complete();

        SampleTimedObserver(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.actual = agVar;
            this.period = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57931s, bVar)) {
                this.f57931s = bVar;
                this.actual.onSubscribe(this);
                AbstractC17743ah ahVar = this.scheduler;
                long j = this.period;
                DisposableHelper.replace(this.timer, ahVar.mo16614a(this, j, j, this.unit));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            cancelTimer();
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            cancelTimer();
            complete();
        }

        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            cancelTimer();
            this.f57931s.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57931s.isDisposed();
        }

        void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.actual.onNext(andSet);
            }
        }
    }

    /* loaded from: classes.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        SampleTimedNoLast(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(agVar, j, timeUnit, ahVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        void complete() {
            this.actual.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip = new AtomicInteger(1);

        SampleTimedEmitLast(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(agVar, j, timeUnit, ahVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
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
