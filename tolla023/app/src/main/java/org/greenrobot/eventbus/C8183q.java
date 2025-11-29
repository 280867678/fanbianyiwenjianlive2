package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.q */
/* loaded from: classes2.dex */
public final class C8183q {

    /* renamed from: a */
    final Object f31707a;

    /* renamed from: b */
    final C8180o f31708b;

    /* renamed from: c */
    volatile boolean f31709c = true;

    public C8183q(Object obj, C8180o c8180o) {
        this.f31707a = obj;
        this.f31708b = c8180o;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8183q) {
            C8183q c8183q = (C8183q) obj;
            return this.f31707a == c8183q.f31707a && this.f31708b.equals(c8183q.f31708b);
        }
        return false;
    }

    public int hashCode() {
        return this.f31707a.hashCode() + this.f31708b.f31693f.hashCode();
    }
}
