package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableTimeout<T, U, V> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17740ae<U> f57994b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> f57995c;

    /* renamed from: d */
    final AbstractC17740ae<? extends T> f57996d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableTimeout$a */
    /* loaded from: classes.dex */
    public interface AbstractC18228a extends ObservableTimeoutTimed.AbstractC18230b {
        void onTimeoutError(long j, Throwable th);
    }

    public ObservableTimeout(AbstractC18590z<T> zVar, AbstractC17740ae<U> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<V>> hVar, AbstractC17740ae<? extends T> aeVar2) {
        super(zVar);
        this.f57994b = aeVar;
        this.f57995c = hVar;
        this.f57996d = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        AbstractC17740ae<? extends T> aeVar = this.f57996d;
        if (aeVar == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(agVar, this.f57995c);
            agVar.onSubscribe(timeoutObserver);
            timeoutObserver.startFirstTimeout(this.f57994b);
            this.f58049a.subscribe(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(agVar, this.f57995c, aeVar);
        agVar.onSubscribe(timeoutFallbackObserver);
        timeoutFallbackObserver.startFirstTimeout(this.f57994b);
        this.f58049a.subscribe(timeoutFallbackObserver);
    }

    /* loaded from: classes.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18228a {
        private static final long serialVersionUID = 3764492702657003550L;
        final AbstractC17742ag<? super T> actual;
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<?>> itemTimeoutIndicator;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<AbstractC17789b> upstream = new AtomicReference<>();

        TimeoutObserver(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<?>> hVar) {
            this.actual = agVar;
            this.itemTimeoutIndicator = hVar;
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
                    AbstractC17789b bVar = this.task.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.actual.onNext(t);
                    try {
                        AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.task.replace(timeoutConsumer)) {
                            aeVar.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.upstream.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.actual.onError(th);
                    }
                }
            }
        }

        void startFirstTimeout(AbstractC17740ae<?> aeVar) {
            if (aeVar != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(timeoutConsumer)) {
                    aeVar.subscribe(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.AbstractC18230b
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.actual.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.AbstractC18228a
        public void onTimeoutError(long j, Throwable th) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
    }

    /* loaded from: classes.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18228a {
        private static final long serialVersionUID = -7508389464265974549L;
        final AbstractC17742ag<? super T> actual;
        AbstractC17740ae<? extends T> fallback;
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<?>> itemTimeoutIndicator;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicLong index = new AtomicLong();
        final AtomicReference<AbstractC17789b> upstream = new AtomicReference<>();

        TimeoutFallbackObserver(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<?>> hVar, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.itemTimeoutIndicator = hVar;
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
                    AbstractC17789b bVar = this.task.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.actual.onNext(t);
                    try {
                        AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.task.replace(timeoutConsumer)) {
                            aeVar.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.upstream.get().dispose();
                        this.index.getAndSet(Long.MAX_VALUE);
                        this.actual.onError(th);
                    }
                }
            }
        }

        void startFirstTimeout(AbstractC17740ae<?> aeVar) {
            if (aeVar != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(timeoutConsumer)) {
                    aeVar.subscribe(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                this.task.dispose();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
                this.task.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.AbstractC18230b
        public void onTimeout(long j) {
            if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                AbstractC17740ae<? extends T> aeVar = this.fallback;
                this.fallback = null;
                aeVar.subscribe(new ObservableTimeoutTimed.C18229a(this.actual, this));
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.AbstractC18228a
        public void onTimeoutError(long j, Throwable th) {
            if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this);
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TimeoutConsumer extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<Object>, AbstractC17789b {
        private static final long serialVersionUID = 8708641127342403073L;
        final long idx;
        final AbstractC18228a parent;

        TimeoutConsumer(long j, AbstractC18228a aVar) {
            this.idx = j;
            this.parent = aVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            AbstractC17789b bVar = (AbstractC17789b) get();
            if (bVar != DisposableHelper.DISPOSED) {
                bVar.dispose();
                lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeout(this.idx);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeoutError(this.idx, th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                this.parent.onTimeout(this.idx);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
