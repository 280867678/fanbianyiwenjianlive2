package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.q */
/* loaded from: classes2.dex */
public final class C7807q {

    /* renamed from: a */
    final Object f30809a;

    /* renamed from: b */
    final C7804o f30810b;

    /* renamed from: c */
    volatile boolean f30811c = true;

    public C7807q(Object obj, C7804o c7804o) {
        this.f30809a = obj;
        this.f30810b = c7804o;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7807q) {
            C7807q c7807q = (C7807q) obj;
            return this.f30809a == c7807q.f30809a && this.f30810b.equals(c7807q.f30810b);
        }
        return false;
    }

    public int hashCode() {
        return this.f30809a.hashCode() + this.f30810b.f30795f.hashCode();
    }
}
