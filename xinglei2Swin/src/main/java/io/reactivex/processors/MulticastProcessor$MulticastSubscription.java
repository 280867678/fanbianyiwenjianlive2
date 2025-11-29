package io.reactivex.processors;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

final class MulticastProcessor$MulticastSubscription<T> extends AtomicLong implements Subscription {
    private static final long serialVersionUID = -363282618957264509L;
    final Subscriber<? super T> downstream;
    long emitted;
    final MulticastProcessor<T> parent;

    MulticastProcessor$MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
        this.downstream = subscriber;
        this.parent = multicastProcessor;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 != Long.MIN_VALUE) {
                    j3 = Long.MAX_VALUE;
                    if (j2 != Long.MAX_VALUE) {
                        long j4 = j2 + j;
                        if (j4 >= 0) {
                            j3 = j4;
                        }
                    } else {
                        return;
                    }
                }
                return;
            } while (!compareAndSet(j2, j3));
            this.parent.drain();
        }
    }

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
        }
    }

    void onNext(T t) {
        if (get() != Long.MIN_VALUE) {
            this.emitted++;
            this.downstream.onNext(t);
        }
    }

    void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        }
    }

    void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }
}
