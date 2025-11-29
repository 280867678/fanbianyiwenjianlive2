package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.QueueSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public enum EmptySubscription implements QueueSubscription<Object> {
    INSTANCE;

    /* renamed from: a */
    public static void m4718a(Throwable th, Subscriber<?> subscriber) {
        subscriber.mo289a((Subscription) INSTANCE);
        subscriber.mo290a(th);
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* renamed from: a */
    public int mo4461a(int i) {
        return i & 2;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        SubscriptionHelper.m4703b(j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public Object poll() {
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    /* renamed from: a */
    public static void m4717a(Subscriber<?> subscriber) {
        subscriber.mo289a((Subscription) INSTANCE);
        subscriber.mo288c();
    }
}
