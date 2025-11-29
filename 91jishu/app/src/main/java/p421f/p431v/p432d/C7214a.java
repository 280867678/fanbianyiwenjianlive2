package p421f.p431v.p432d;

import p421f.p431v.C7210a;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.v.d.a */
/* loaded from: classes2.dex */
public class C7214a extends C7210a {
    @Override // p421f.p431v.C7210a
    /* renamed from: a */
    public void mo1891a(Throwable th, Throwable th2) {
        C7261l.m1863e(th, "cause");
        C7261l.m1863e(th2, "exception");
        th.addSuppressed(th2);
    }
}
