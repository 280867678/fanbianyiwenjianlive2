package rxc.internal.subscriptions;

import rxc.Subscription;

/* loaded from: classes6.dex */
public enum Unsubscribed implements Subscription {
    INSTANCE;

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return true;
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
    }
}
