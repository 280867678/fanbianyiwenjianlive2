package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.Nullable;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {

    /* renamed from: a */
    public final Subscriber<? super T> f39788a;

    /* renamed from: b */
    public T f39789b;

    public DeferredScalarSubscription(Subscriber<? super T> subscriber) {
        this.f39788a = subscriber;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* renamed from: a */
    public final int mo4461a(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public final void mo287c(long j) {
        T t;
        if (SubscriptionHelper.m4703b(j)) {
            do {
                int i = get();
                if ((i & (-2)) == 0) {
                    if (i == 1) {
                        if (compareAndSet(1, 3) && (t = this.f39789b) != null) {
                            this.f39789b = null;
                            Subscriber<? super T> subscriber = this.f39788a;
                            subscriber.mo291a((Subscriber<? super T>) t);
                            if (get() != 4) {
                                subscriber.mo288c();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    public void cancel() {
        set(4);
        this.f39789b = null;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.f39789b = null;
    }

    /* renamed from: d */
    public final void m4720d(T t) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) == 0) {
                if (i == 2) {
                    lazySet(3);
                    Subscriber<? super T> subscriber = this.f39788a;
                    subscriber.mo291a((Subscriber<? super T>) t);
                    if (get() != 4) {
                        subscriber.mo288c();
                        return;
                    }
                    return;
                }
                this.f39789b = t;
                if (!compareAndSet(0, 1)) {
                    i = get();
                    if (i == 4) {
                        this.f39789b = null;
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.f39789b = t;
        lazySet(16);
        Subscriber<? super T> subscriber2 = this.f39788a;
        subscriber2.mo291a((Subscriber<? super T>) t);
        if (get() != 4) {
            subscriber2.mo288c();
        }
    }

    /* renamed from: e */
    public final boolean m4719e() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t = this.f39789b;
        this.f39789b = null;
        return t;
    }

    /* renamed from: d */
    public final boolean m4721d() {
        return get() == 4;
    }
}
