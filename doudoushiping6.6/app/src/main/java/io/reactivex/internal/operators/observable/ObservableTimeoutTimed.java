package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableTimeoutTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57997b;

    /* renamed from: c */
    final TimeUnit f57998c;

    /* renamed from: d */
    final AbstractC17743ah f57999d;

    /* renamed from: e */
    final AbstractC17740ae<? extends T> f58000e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$b */
    /* loaded from: classes.dex */
    public interface AbstractC18230b {
        void onTimeout(long j);
    }

    public ObservableTimeoutTimed(AbstractC18590z<T> zVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17740ae<? extends T> aeVar) {
        super(zVar);
        this.f57997b = j;
        this.f57998c = timeUnit;
        this.f57999d = ahVar;
        this.f58000e = aeVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        if (this.f58000e == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(agVar, this.f57997b, this.f57998c, this.f57999d.mo16608b());
            agVar.onSubscribe(timeoutObserver);
            timeoutObserver.startTimeout(0L);
            this.f58049a.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(agVar, this.f57997b, this.f57998c, this.f57999d.mo16608b(), this.f58000e);
        agVar.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.startTimeout(0L);
        this.f58049a.subscribe(timeoutFallbackObserver);
    }

    /* loaded from: classes.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18230b {
        private static final long serialVersionUID = 3764492702657003550L;
        final AbstractC17742ag<? super T> actual;
        final long timeout;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<AbstractC17789b> upstream = new AtomicReference<>();

        TimeoutObserver(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar) {
            this.actual = agVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.task.get().dispose();
                    this.actual.onNext(t);
                    startTimeout(j2);
                }
            }
        }

        void startTimeout(long j) {
            this.task.replace(this.worker.mo16603a(new RunnableC18231c(j, this), this.timeout, this.unit));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                this.worker.dispose();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.AbstractC18230b
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.actual.onError(new TimeoutException());
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$c */
    /* loaded from: classes.dex */
    public static final class RunnableC18231c implements Runnable {

        /* renamed from: a */
        final AbstractC18230b f58003a;

        /* renamed from: b */
        final long f58004b;

        RunnableC18231c(long j, AbstractC18230b bVar) {
            this.f58004b = j;
            this.f58003a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f58003a.onTimeout(this.f58004b);
        }
    }

    /* loaded from: classes.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18230b {
        private static final long serialVersionUID = 3764492702657003550L;
        final AbstractC17742ag<? super T> actual;
        AbstractC17740ae<? extends T> fallback;
        final long timeout;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicLong index = new AtomicLong();
        final AtomicReference<AbstractC17789b> upstream = new AtomicReference<>();

        TimeoutFallbackObserver(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar;
            this.fallback = aeVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            long j = this.index.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.index.compareAndSet(j, j2)) {
                    this.task.get().dispose();
                    this.actual.onNext(t);
                    startTimeout(j2);
                }
            }
        }

        void startTimeout(long j) {
            this.task.replace(this.worker.mo16603a(new RunnableC18231c(j, this), this.timeout, this.unit));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                this.worker.dispose();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.AbstractC18230b
        public void onTimeout(long j) {
            if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                AbstractC17740ae<? extends T> aeVar = this.fallback;
                this.fallback = null;
                aeVar.subscribe(new C18229a(this.actual, this));
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeoutTimed$a */
    /* loaded from: classes.dex */
    static final class C18229a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58001a;

        /* renamed from: b */
        final AtomicReference<AbstractC17789b> f58002b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18229a(AbstractC17742ag<? super T> agVar, AtomicReference<AbstractC17789b> atomicReference) {
            this.f58001a = agVar;
            this.f58002b = atomicReference;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f58002b, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58001a.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58001a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58001a.onComplete();
        }
    }
}
