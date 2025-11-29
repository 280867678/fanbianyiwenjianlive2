package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeObserveOn<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f57531b;

    public MaybeObserveOn(AbstractC18587w<T> wVar, AbstractC17743ah ahVar) {
        super(wVar);
        this.f57531b = ahVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new ObserveOnMaybeObserver(tVar, this.f57531b));
    }

    /* loaded from: classes.dex */
    static final class ObserveOnMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T>, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final AbstractC18584t<? super T> actual;
        Throwable error;
        final AbstractC17743ah scheduler;
        T value;

        ObserveOnMaybeObserver(AbstractC18584t<? super T> tVar, AbstractC17743ah ahVar) {
            this.actual = tVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.actual.onError(th);
                return;
            }
            T t = this.value;
            if (t != null) {
                this.value = null;
                this.actual.onSuccess(t);
                return;
            }
            this.actual.onComplete();
        }
    }
}
