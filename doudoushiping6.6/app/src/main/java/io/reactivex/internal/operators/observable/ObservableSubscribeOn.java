package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableSubscribeOn<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f57968b;

    public ObservableSubscribeOn(AbstractC17740ae<T> aeVar, AbstractC17743ah ahVar) {
        super(aeVar);
        this.f57968b = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(agVar);
        agVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.setDisposable(this.f57968b.mo16610a(new RunnableC18227a(subscribeOnObserver)));
    }

    /* loaded from: classes3.dex */
    static final class SubscribeOnObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 8094547886072529208L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: s */
        final AtomicReference<AbstractC17789b> f57969s = new AtomicReference<>();

        SubscribeOnObserver(AbstractC17742ag<? super T> agVar) {
            this.actual = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f57969s, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f57969s);
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        void setDisposable(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableSubscribeOn$a */
    /* loaded from: classes3.dex */
    final class RunnableC18227a implements Runnable {

        /* renamed from: b */
        private final SubscribeOnObserver<T> f57971b;

        RunnableC18227a(SubscribeOnObserver<T> subscribeOnObserver) {
            this.f57971b = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.f58049a.subscribe(this.f57971b);
        }
    }
}
