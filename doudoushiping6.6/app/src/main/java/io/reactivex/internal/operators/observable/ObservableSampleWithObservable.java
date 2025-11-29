package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableSampleWithObservable<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17740ae<?> f57932b;

    /* renamed from: c */
    final boolean f57933c;

    public ObservableSampleWithObservable(AbstractC17740ae<T> aeVar, AbstractC17740ae<?> aeVar2, boolean z) {
        super(aeVar);
        this.f57932b = aeVar2;
        this.f57933c = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18560l lVar = new C18560l(agVar);
        if (this.f57933c) {
            this.f58049a.subscribe(new SampleMainEmitLast(lVar, this.f57932b));
        } else {
            this.f58049a.subscribe(new SampleMainNoLast(lVar, this.f57932b));
        }
    }

    /* loaded from: classes.dex */
    static abstract class SampleMainObserver<T> extends AtomicReference<T> implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -3517602651313910099L;
        final AbstractC17742ag<? super T> actual;
        final AtomicReference<AbstractC17789b> other = new AtomicReference<>();

        /* renamed from: s */
        AbstractC17789b f57934s;
        final AbstractC17740ae<?> sampler;

        abstract void completeMain();

        abstract void completeOther();

        abstract void run();

        SampleMainObserver(AbstractC17742ag<? super T> agVar, AbstractC17740ae<?> aeVar) {
            this.actual = agVar;
            this.sampler = aeVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57934s, bVar)) {
                this.f57934s = bVar;
                this.actual.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new C18223a(this));
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.other);
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            completeMain();
        }

        boolean setOther(AbstractC17789b bVar) {
            return DisposableHelper.setOnce(this.other, bVar);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.other);
            this.f57934s.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
        }

        public void error(Throwable th) {
            this.f57934s.dispose();
            this.actual.onError(th);
        }

        public void complete() {
            this.f57934s.dispose();
            completeOther();
        }

        void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.actual.onNext(andSet);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableSampleWithObservable$a */
    /* loaded from: classes.dex */
    static final class C18223a<T> implements AbstractC17742ag<Object> {

        /* renamed from: a */
        final SampleMainObserver<T> f57935a;

        C18223a(SampleMainObserver<T> sampleMainObserver) {
            this.f57935a = sampleMainObserver;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57935a.setOther(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            this.f57935a.run();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57935a.error(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57935a.complete();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        SampleMainNoLast(AbstractC17742ag<? super T> agVar, AbstractC17740ae<?> aeVar) {
            super(agVar, aeVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void completeMain() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void completeOther() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void run() {
            emit();
        }
    }

    /* loaded from: classes.dex */
    static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        volatile boolean done;
        final AtomicInteger wip = new AtomicInteger();

        SampleMainEmitLast(AbstractC17742ag<? super T> agVar, AbstractC17740ae<?> aeVar) {
            super(agVar, aeVar);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void completeMain() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                emit();
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void completeOther() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                emit();
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        void run() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    boolean z = this.done;
                    emit();
                    if (z) {
                        this.actual.onComplete();
                        return;
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }
}
