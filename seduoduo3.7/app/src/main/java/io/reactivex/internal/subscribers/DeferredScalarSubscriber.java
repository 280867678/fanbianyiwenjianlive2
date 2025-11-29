package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T> {

    /* renamed from: c */
    public Subscription f39747c;

    /* renamed from: d */
    public boolean f39748d;

    public DeferredScalarSubscriber(Subscriber<? super R> subscriber) {
        super(subscriber);
    }

    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f39747c, subscription)) {
            this.f39747c = subscription;
            this.f39788a.mo289a((Subscription) this);
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    /* renamed from: c */
    public void mo288c() {
        if (this.f39748d) {
            m4720d(this.f39789b);
        } else {
            this.f39788a.mo288c();
        }
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
    public void cancel() {
        super.cancel();
        this.f39747c.cancel();
    }

    /* renamed from: a */
    public void mo290a(Throwable th) {
        this.f39789b = null;
        this.f39788a.mo290a(th);
    }
}
