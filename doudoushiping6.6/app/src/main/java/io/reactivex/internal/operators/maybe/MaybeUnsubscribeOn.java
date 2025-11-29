package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeUnsubscribeOn<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f57560b;

    public MaybeUnsubscribeOn(AbstractC18587w<T> wVar, AbstractC17743ah ahVar) {
        super(wVar);
        this.f57560b = ahVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new UnsubscribeOnMaybeObserver(tVar, this.f57560b));
    }

    /* loaded from: classes.dex */
    static final class UnsubscribeOnMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T>, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        final AbstractC18584t<? super T> actual;

        /* renamed from: ds */
        AbstractC17789b f57561ds;
        final AbstractC17743ah scheduler;

        UnsubscribeOnMaybeObserver(AbstractC18584t<? super T> tVar, AbstractC17743ah ahVar) {
            this.actual = tVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b andSet = getAndSet(DisposableHelper.DISPOSED);
            if (andSet != DisposableHelper.DISPOSED) {
                this.f57561ds = andSet;
                this.scheduler.mo16610a(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f57561ds.dispose();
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
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
