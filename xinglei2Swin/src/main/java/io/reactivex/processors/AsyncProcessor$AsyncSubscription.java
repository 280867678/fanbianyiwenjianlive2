package io.reactivex.processors;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

final class AsyncProcessor$AsyncSubscription<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final AsyncProcessor<T> parent;

    AsyncProcessor$AsyncSubscription(Subscriber<? super T> subscriber, AsyncProcessor<T> asyncProcessor) {
        super(subscriber);
        this.parent = asyncProcessor;
    }

    public void cancel() {
        if (super.tryCancel()) {
            this.parent.remove(this);
        }
    }

    void onComplete() {
        if (!isCancelled()) {
            this.downstream.onComplete();
        }
    }

    void onError(Throwable th) {
        if (isCancelled()) {
            RxJavaPlugins.onError(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
