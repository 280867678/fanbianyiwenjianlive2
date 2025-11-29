package p421f.p441z;

import p421f.p435x.p437c.C7261l;

/* renamed from: f.z.e */
/* loaded from: classes2.dex */
class C7286e {
    /* renamed from: a */
    public static final void m1803a(boolean z, Number number) {
        C7261l.m1863e(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
