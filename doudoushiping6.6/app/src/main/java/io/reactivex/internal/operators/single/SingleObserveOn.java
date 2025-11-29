package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleObserveOn<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58669a;

    /* renamed from: b */
    final AbstractC17743ah f58670b;

    public SingleObserveOn(AbstractC17761ao<T> aoVar, AbstractC17743ah ahVar) {
        this.f58669a = aoVar;
        this.f58670b = ahVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58669a.mo17163a(new ObserveOnSingleObserver(alVar, this.f58670b));
    }

    /* loaded from: classes.dex */
    static final class ObserveOnSingleObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        final AbstractC17751al<? super T> actual;
        Throwable error;
        final AbstractC17743ah scheduler;
        T value;

        ObserveOnSingleObserver(AbstractC17751al<? super T> alVar, AbstractC17743ah ahVar) {
            this.actual = alVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.actual.onError(th);
            } else {
                this.actual.onSuccess((T) this.value);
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
