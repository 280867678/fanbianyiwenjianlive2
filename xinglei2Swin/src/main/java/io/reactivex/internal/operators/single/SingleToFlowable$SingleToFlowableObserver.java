package io.reactivex.internal.operators.single;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;

final class SingleToFlowable$SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements SingleObserver<T> {
    private static final long serialVersionUID = 187782011903685568L;
    Disposable upstream;

    SingleToFlowable$SingleToFlowableObserver(Subscriber<? super T> subscriber) {
        super(subscriber);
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
        this.downstream.onError(th);
    }

    public void cancel() {
        super.cancel();
        this.upstream.dispose();
    }
}
