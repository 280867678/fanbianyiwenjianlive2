package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleUnsubscribeOn<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58689a;

    /* renamed from: b */
    final AbstractC17743ah f58690b;

    public SingleUnsubscribeOn(AbstractC17761ao<T> aoVar, AbstractC17743ah ahVar) {
        this.f58689a = aoVar;
        this.f58690b = ahVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58689a.mo17163a(new UnsubscribeOnSingleObserver(alVar, this.f58690b));
    }

    /* loaded from: classes.dex */
    static final class UnsubscribeOnSingleObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        final AbstractC17751al<? super T> actual;

        /* renamed from: ds */
        AbstractC17789b f58691ds;
        final AbstractC17743ah scheduler;

        UnsubscribeOnSingleObserver(AbstractC17751al<? super T> alVar, AbstractC17743ah ahVar) {
            this.actual = alVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17789b andSet = getAndSet(DisposableHelper.DISPOSED);
            if (andSet != DisposableHelper.DISPOSED) {
                this.f58691ds = andSet;
                this.scheduler.mo16610a(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f58691ds.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }
    }
}
