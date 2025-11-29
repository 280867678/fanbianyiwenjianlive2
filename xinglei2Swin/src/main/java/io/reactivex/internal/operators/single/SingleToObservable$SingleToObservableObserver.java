package io.reactivex.internal.operators.single;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

final class SingleToObservable$SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements SingleObserver<T> {
    private static final long serialVersionUID = 3786543492451018833L;
    Disposable upstream;

    SingleToObservable$SingleToObservableObserver(Observer<? super T> observer) {
        super(observer);
    }

    public void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.upstream, disposable)) {
            this.upstream = disposable;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        complete(t);
    }

    public void onError(Throwable th) {
        error(th);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }
}
