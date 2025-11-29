package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements xs<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final sw<? super T> subscriber;
    final T value;

    public ScalarSubscription(sw<? super T> swVar, T t) {
        this.subscriber = swVar;
        this.value = t;
    }

    @Override // defpackage.tw
    public void cancel() {
        lazySet(2);
    }

    @Override // defpackage.at
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // defpackage.at
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // defpackage.at
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.at
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // defpackage.tw
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            sw<? super T> swVar = this.subscriber;
            swVar.onNext((T) this.value);
            if (get() != 2) {
                swVar.onComplete();
            }
        }
    }

    @Override // defpackage.ws
    public int requestFusion(int i) {
        return i & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
