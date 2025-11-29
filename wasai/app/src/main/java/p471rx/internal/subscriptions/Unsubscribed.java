package p471rx.internal.subscriptions;

import p471rx.Subscription;

/* renamed from: rx.internal.subscriptions.Unsubscribed */
/* loaded from: classes2.dex */
public enum Unsubscribed implements Subscription {
    INSTANCE;

    @Override // p471rx.Subscription
    public boolean isUnsubscribed() {
        return true;
    }

    @Override // p471rx.Subscription
    public void unsubscribe() {
    }
}
