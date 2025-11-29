package p063c.p120j.p197d.p217z.p218c;

import p063c.p120j.p197d.C2971q;

/* renamed from: c.j.d.z.c.i */
/* loaded from: classes.dex */
public final class C3105i {

    /* renamed from: a */
    private final boolean f12827a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3105i(boolean z) {
        this.f12827a = z;
    }

    /* renamed from: a */
    public void m16194a(C2971q[] c2971qArr) {
        if (!this.f12827a || c2971qArr == null || c2971qArr.length < 3) {
            return;
        }
        C2971q c2971q = c2971qArr[0];
        c2971qArr[0] = c2971qArr[2];
        c2971qArr[2] = c2971q;
    }
}
