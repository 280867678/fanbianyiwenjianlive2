package h.a.a;

/* compiled from: Subscription.java */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Object f14702a;

    /* renamed from: b  reason: collision with root package name */
    public final n f14703b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f14704c = true;

    public p(Object obj, n nVar) {
        this.f14702a = obj;
        this.f14703b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f14702a == pVar.f14702a && this.f14703b.equals(pVar.f14703b);
    }

    public int hashCode() {
        return this.f14702a.hashCode() + this.f14703b.f14689f.hashCode();
    }
}
