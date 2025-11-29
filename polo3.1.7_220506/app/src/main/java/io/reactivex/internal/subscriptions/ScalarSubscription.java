package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import io1.reactivex.p484b0.p487c.QueueSubscription;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements QueueSubscription<T> {
    public static final int CANCELLED = 2;
    public static final int NO_REQUEST = 0;
    public static final int REQUESTED = 1;
    public static final long serialVersionUID = -3830916580126663321L;
    public final Subscriber<? super T> subscriber;
    public final T value;

    public ScalarSubscription(Subscriber<? super T> bVar, T t) {
        this.subscriber = bVar;
        this.value = t;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        lazySet(2);
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            Subscriber<? super T> bVar = this.subscriber;
            bVar.onNext((T) this.value);
            if (get() != 2) {
                bVar.onComplete();
            }
        }
    }

    @Override // p481f.p482a.p484b0.p487c.QueueFuseable
    public int requestFusion(int i) {
        return i & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
