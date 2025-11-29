package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f39778a;

    /* renamed from: b */
    public final AtomicThrowable f39779b = new AtomicThrowable();

    /* renamed from: c */
    public final AtomicLong f39780c = new AtomicLong();

    /* renamed from: d */
    public final AtomicReference<Subscription> f39781d = new AtomicReference<>();

    /* renamed from: e */
    public final AtomicBoolean f39782e = new AtomicBoolean();

    /* renamed from: f */
    public volatile boolean f39783f;

    public StrictSubscriber(Subscriber<? super T> subscriber) {
        this.f39778a = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (this.f39782e.compareAndSet(false, true)) {
            this.f39778a.mo289a((Subscription) this);
            SubscriptionHelper.m4707a(this.f39781d, this.f39780c, subscription);
            return;
        }
        subscription.cancel();
        cancel();
        mo290a((Throwable) new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        if (j <= 0) {
            cancel();
            mo290a((Throwable) new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        SubscriptionHelper.m4708a(this.f39781d, this.f39780c, j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (!this.f39783f) {
            SubscriptionHelper.m4709a(this.f39781d);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        this.f39783f = true;
        HalfSerializer.m4667a(this.f39778a, this, this.f39779b);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        HalfSerializer.m4669a(this.f39778a, t, this, this.f39779b);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        this.f39783f = true;
        HalfSerializer.m4668a((Subscriber<?>) this.f39778a, th, (AtomicInteger) this, this.f39779b);
    }
}
