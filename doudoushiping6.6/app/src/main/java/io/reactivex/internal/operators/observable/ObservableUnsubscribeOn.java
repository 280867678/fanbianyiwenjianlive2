package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class ObservableUnsubscribeOn<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f58008b;

    public ObservableUnsubscribeOn(AbstractC17740ae<T> aeVar, AbstractC17743ah ahVar) {
        super(aeVar);
        this.f58008b = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new UnsubscribeObserver(agVar, this.f58008b));
    }

    /* loaded from: classes.dex */
    static final class UnsubscribeObserver<T> extends AtomicBoolean implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 1015244841293359600L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: s */
        AbstractC17789b f58009s;
        final AbstractC17743ah scheduler;

        UnsubscribeObserver(AbstractC17742ag<? super T> agVar, AbstractC17743ah ahVar) {
            this.actual = agVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58009s, bVar)) {
                this.f58009s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!get()) {
                this.actual.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (get()) {
                C17793a.m17090a(th);
            } else {
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!get()) {
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.scheduler.mo16610a(new RunnableC18232a());
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }

        /* renamed from: io.reactivex.internal.operators.observable.ObservableUnsubscribeOn$UnsubscribeObserver$a */
        /* loaded from: classes.dex */
        final class RunnableC18232a implements Runnable {
            RunnableC18232a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeObserver.this.f58009s.dispose();
            }
        }
    }
}
