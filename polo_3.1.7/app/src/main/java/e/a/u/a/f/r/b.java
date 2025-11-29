package e.a.u.a.f.r;

import e.a.u.a.d.c0;

/* compiled from: AbstractSSEHandler.java */
/* loaded from: classes.dex */
public abstract class b extends a implements c0 {
    public abstract c0 c();

    @Override // e.a.u.a.d.c0
    public final void setSSEAlgorithm(String str) {
        c0 c2 = c();
        if (c2 != null) {
            c2.setSSEAlgorithm(str);
        }
    }

    @Override // e.a.u.a.d.c0
    public final void setSSECustomerAlgorithm(String str) {
        c0 c2 = c();
        if (c2 != null) {
            c2.setSSECustomerAlgorithm(str);
        }
    }

    @Override // e.a.u.a.d.c0
    public final void setSSECustomerKeyMd5(String str) {
        c0 c2 = c();
        if (c2 != null) {
            c2.setSSECustomerKeyMd5(str);
        }
    }
}
