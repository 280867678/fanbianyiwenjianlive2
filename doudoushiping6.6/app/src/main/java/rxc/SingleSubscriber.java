package rxc;

import rxc.internal.util.SubscriptionList;

/* loaded from: classes6.dex */
public abstract class SingleSubscriber<T> implements Subscription {

    /* renamed from: cs */
    private final SubscriptionList f67589cs = new SubscriptionList();

    public abstract void onError(Throwable th);

    public abstract void onSuccess(T t);

    public final void add(Subscription subscription) {
        this.f67589cs.add(subscription);
    }

    @Override // rxc.Subscription
    public final void unsubscribe() {
        this.f67589cs.unsubscribe();
    }

    @Override // rxc.Subscription
    public final boolean isUnsubscribed() {
        return this.f67589cs.isUnsubscribed();
    }
}
