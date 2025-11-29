package org.greenrobot.eventbus;

/* compiled from: Subscription.java */
/* loaded from: classes2.dex */
final class p {
    final Object a;
    final n b;
    volatile boolean c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Object obj, n nVar) {
        this.a = obj;
        this.b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.b.equals(pVar.b);
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.f.hashCode();
    }
}
