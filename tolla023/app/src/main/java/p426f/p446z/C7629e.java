package p426f.p446z;

import p426f.p440x.p442c.C7603l;

/* renamed from: f.z.e */
/* loaded from: classes2.dex */
class C7629e {
    /* renamed from: a */
    public static final void m1920a(boolean z, Number number) {
        C7603l.m1980e(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
