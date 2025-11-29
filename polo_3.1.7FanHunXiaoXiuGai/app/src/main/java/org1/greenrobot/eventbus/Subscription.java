package org1.greenrobot.eventbus;

/* renamed from: h.a.a.p */
/* loaded from: classes2.dex */
public final class Subscription {

    /* renamed from: a */
    public final Object f20998a;

    /* renamed from: b */
    public final SubscriberMethod f20999b;

    /* renamed from: c */
    public volatile boolean f21000c = true;

    public Subscription(Object obj, SubscriberMethod nVar) {
        this.f20998a = obj;
        this.f20999b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription pVar = (Subscription) obj;
        return this.f20998a == pVar.f20998a && this.f20999b.equals(pVar.f20999b);
    }

    public int hashCode() {
        return this.f20998a.hashCode() + this.f20999b.f20985f.hashCode();
    }
}
