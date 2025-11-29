package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17828l;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements AbstractC17828l<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final AbstractC20360c<? super T> subscriber;
    final T value;

    @Override // io.reactivex.internal.p472a.AbstractC17827k
    public int requestFusion(int i) {
        return i & 1;
    }

    public ScalarSubscription(AbstractC20360c<? super T> cVar, T t) {
        this.subscriber = cVar;
        this.value = t;
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            AbstractC20360c<? super T> cVar = this.subscriber;
            cVar.onNext((T) this.value);
            if (get() != 2) {
                cVar.onComplete();
            }
        }
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        lazySet(2);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        lazySet(1);
    }
}
