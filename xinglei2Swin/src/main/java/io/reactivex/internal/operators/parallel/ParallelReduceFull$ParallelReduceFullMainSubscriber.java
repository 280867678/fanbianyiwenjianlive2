package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.parallel.ParallelReduceFull.ParallelReduceFullInnerSubscriber;
import io.reactivex.internal.operators.parallel.ParallelReduceFull.SlotPair;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

final class ParallelReduceFull$ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = -5370107872170712765L;
    final AtomicReference<SlotPair<T>> current = new AtomicReference();
    final AtomicReference<Throwable> error = new AtomicReference();
    final BiFunction<T, T, T> reducer;
    final AtomicInteger remaining = new AtomicInteger();
    final ParallelReduceFullInnerSubscriber<T>[] subscribers;

    ParallelReduceFull$ParallelReduceFullMainSubscriber(Subscriber<? super T> subscriber, int i, BiFunction<T, T, T> biFunction) {
        super(subscriber);
        subscriber = new ParallelReduceFullInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            subscriber[i2] = new ParallelReduceFullInnerSubscriber(this, biFunction);
        }
        this.subscribers = subscriber;
        this.reducer = biFunction;
        this.remaining.lazySet(i);
    }

    SlotPair<T> addValue(T t) {
        while (true) {
            SlotPair<T> slotPair = (SlotPair) this.current.get();
            if (slotPair == null) {
                slotPair = new SlotPair();
                if (!this.current.compareAndSet(null, slotPair)) {
                }
            }
            int tryAcquireSlot = slotPair.tryAcquireSlot();
            if (tryAcquireSlot >= 0) {
                break;
            }
            this.current.compareAndSet(slotPair, null);
        }
        if (tryAcquireSlot == 0) {
            slotPair.first = t;
        } else {
            slotPair.second = t;
        }
        if (slotPair.releaseSlot() == null) {
            return null;
        }
        this.current.compareAndSet(slotPair, null);
        return slotPair;
    }

    public void cancel() {
        for (ParallelReduceFullInnerSubscriber cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    void innerError(Throwable th) {
        if (this.error.compareAndSet(null, th)) {
            cancel();
            this.downstream.onError(th);
        } else if (th != this.error.get()) {
            RxJavaPlugins.onError(th);
        }
    }

    void innerComplete(T t) {
        if (t != null) {
            while (true) {
                t = addValue(t);
                if (t == null) {
                    break;
                }
                try {
                    t = ObjectHelper.requireNonNull(this.reducer.apply(t.first, t.second), "The reducer returned a null value");
                } catch (T t2) {
                    Exceptions.throwIfFatal(t2);
                    innerError(t2);
                    return;
                }
            }
        }
        if (this.remaining.decrementAndGet() == null) {
            SlotPair slotPair = (SlotPair) this.current.get();
            this.current.lazySet(null);
            if (slotPair != null) {
                complete(slotPair.first);
            } else {
                this.downstream.onComplete();
            }
        }
    }
}
