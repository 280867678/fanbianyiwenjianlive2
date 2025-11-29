package i.b.a;

/* compiled from: Subscription.java */
/* loaded from: classes.dex */
final class n {

    /* renamed from: a  reason: collision with root package name */
    final Object f12665a;

    /* renamed from: b  reason: collision with root package name */
    final l f12666b;

    /* renamed from: c  reason: collision with root package name */
    volatile boolean f12667c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Object obj, l lVar) {
        this.f12665a = obj;
        this.f12666b = lVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f12665a == nVar.f12665a && this.f12666b.equals(nVar.f12666b);
    }

    public int hashCode() {
        return this.f12665a.hashCode() + this.f12666b.f12647f.hashCode();
    }
}
