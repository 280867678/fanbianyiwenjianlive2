package p471rx;

import p471rx.internal.util.SubscriptionList;

/* renamed from: rx.SingleSubscriber */
/* loaded from: classes2.dex */
public abstract class SingleSubscriber<T> implements Subscription {

    /* renamed from: cs */
    private final SubscriptionList f26421cs = new SubscriptionList();

    public abstract void onError(Throwable th);

    public abstract void onSuccess(T t);

    public final void add(Subscription subscription) {
        this.f26421cs.add(subscription);
    }

    @Override // p471rx.Subscription
    public final void unsubscribe() {
        this.f26421cs.unsubscribe();
    }

    @Override // p471rx.Subscription
    public final boolean isUnsubscribed() {
        return this.f26421cs.isUnsubscribed();
    }
}
