package tencent.p735wt;

/* renamed from: tencent.wt.q */
/* loaded from: classes.dex */
public final class Subscription {

    /* renamed from: a */
    public final Object f24008a;

    /* renamed from: b */
    public final SubscriberMethod f24009b;

    /* renamed from: c */
    public volatile boolean f24010c = true;

    public Subscription(Object obj, SubscriberMethod oVar) {
        this.f24008a = obj;
        this.f24009b = oVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription qVar = (Subscription) obj;
        return this.f24008a == qVar.f24008a && this.f24009b.equals(qVar.f24009b);
    }

    public int hashCode() {
        return this.f24009b.f23998f.hashCode() + this.f24008a.hashCode();
    }
}
