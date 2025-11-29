package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.QueueSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements QueueSubscription<T> {

    /* renamed from: a */
    public final T f39792a;

    /* renamed from: b */
    public final Subscriber<? super T> f39793b;

    public ScalarSubscription(Subscriber<? super T> subscriber, T t) {
        this.f39793b = subscriber;
        this.f39792a = t;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* renamed from: a */
    public int mo4461a(int i) {
        return i & 1;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        if (SubscriptionHelper.m4703b(j) && compareAndSet(0, 1)) {
            Subscriber<? super T> subscriber = this.f39793b;
            subscriber.mo291a((Subscriber<? super T>) ((T) this.f39792a));
            if (get() != 2) {
                subscriber.mo288c();
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        lazySet(2);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        lazySet(1);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f39792a;
    }
}
