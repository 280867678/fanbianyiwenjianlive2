package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.p */
/* loaded from: classes3.dex */
public final class C21116p {

    /* renamed from: a */
    final Object f65572a;

    /* renamed from: b */
    final C21113n f65573b;

    /* renamed from: c */
    volatile boolean f65574c = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21116p(Object obj, C21113n nVar) {
        this.f65572a = obj;
        this.f65573b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C21116p)) {
            return false;
        }
        C21116p pVar = (C21116p) obj;
        return this.f65572a == pVar.f65572a && this.f65573b.equals(pVar.f65573b);
    }

    public int hashCode() {
        return this.f65572a.hashCode() + this.f65573b.f65554f.hashCode();
    }
}
