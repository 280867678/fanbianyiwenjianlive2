package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeSubscribeOn<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f57536b;

    public MaybeSubscribeOn(AbstractC18587w<T> wVar, AbstractC17743ah ahVar) {
        super(wVar);
        this.f57536b = ahVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(tVar);
        tVar.onSubscribe(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.task.replace(this.f57536b.mo16610a(new RunnableC18130a(subscribeOnMaybeObserver, this.f57570a)));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeSubscribeOn$a */
    /* loaded from: classes.dex */
    static final class RunnableC18130a<T> implements Runnable {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57537a;

        /* renamed from: b */
        final AbstractC18587w<T> f57538b;

        RunnableC18130a(AbstractC18584t<? super T> tVar, AbstractC18587w<T> wVar) {
            this.f57537a = tVar;
            this.f57538b = wVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f57538b.mo15538a(this.f57537a);
        }
    }

    /* loaded from: classes.dex */
    static final class SubscribeOnMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 8571289934935992137L;
        final AbstractC18584t<? super T> actual;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnMaybeObserver(AbstractC18584t<? super T> tVar) {
            this.actual = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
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
