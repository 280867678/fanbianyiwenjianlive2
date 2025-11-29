package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.q */
/* loaded from: classes2.dex */
public final class C7780q {

    /* renamed from: a */
    final Object f27960a;

    /* renamed from: b */
    final C7777o f27961b;

    /* renamed from: c */
    volatile boolean f27962c = true;

    public C7780q(Object obj, C7777o c7777o) {
        this.f27960a = obj;
        this.f27961b = c7777o;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7780q) {
            C7780q c7780q = (C7780q) obj;
            return this.f27960a == c7780q.f27960a && this.f27961b.equals(c7780q.f27961b);
        }
        return false;
    }

    public int hashCode() {
        return this.f27960a.hashCode() + this.f27961b.f27946f.hashCode();
    }
}
