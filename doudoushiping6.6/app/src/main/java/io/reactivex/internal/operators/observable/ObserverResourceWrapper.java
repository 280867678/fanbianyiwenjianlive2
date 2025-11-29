package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b {
    private static final long serialVersionUID = -8612022020200669122L;
    final AbstractC17742ag<? super T> actual;
    final AtomicReference<AbstractC17789b> subscription = new AtomicReference<>();

    public ObserverResourceWrapper(AbstractC17742ag<? super T> agVar) {
        this.actual = agVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.setOnce(this.subscription, bVar)) {
            this.actual.onSubscribe(this);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        this.actual.onNext(t);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        dispose();
        this.actual.onError(th);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        dispose();
        this.actual.onComplete();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this.subscription);
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.subscription.get() == DisposableHelper.DISPOSED;
    }

    public void setResource(AbstractC17789b bVar) {
        DisposableHelper.set(this, bVar);
    }
}
