package org.greenrobot.eventbus;

/* loaded from: classes3.dex */
public final class Subscription {

    /* renamed from: a */
    public final Object f44311a;

    /* renamed from: b */
    public final SubscriberMethod f44312b;

    /* renamed from: c */
    public volatile boolean f44313c = true;

    public Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.f44311a = obj;
        this.f44312b = subscriberMethod;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.f44311a == subscription.f44311a && this.f44312b.equals(subscription.f44312b);
    }

    public int hashCode() {
        return this.f44311a.hashCode() + this.f44312b.f44297f.hashCode();
    }
}
