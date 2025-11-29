package io.reactivex.internal.subscriptions;

import f.a.b0.c.h;
import h.b.b;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements h<T> {
    public static final int CANCELLED = 2;
    public static final int NO_REQUEST = 0;
    public static final int REQUESTED = 1;
    public static final long serialVersionUID = -3830916580126663321L;
    public final b<? super T> subscriber;
    public final T value;

    public ScalarSubscription(b<? super T> bVar, T t) {
        this.subscriber = bVar;
        this.value = t;
    }

    @Override // h.b.c
    public void cancel() {
        lazySet(2);
    }

    @Override // f.a.b0.c.k
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // f.a.b0.c.k
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // f.a.b0.c.k
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // h.b.c
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            b<? super T> bVar = this.subscriber;
            bVar.onNext((T) this.value);
            if (get() != 2) {
                bVar.onComplete();
            }
        }
    }

    @Override // f.a.b0.c.g
    public int requestFusion(int i2) {
        return i2 & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
