package p063c.p120j.p197d.p201u;

import p063c.p120j.p197d.C2964j;

/* renamed from: c.j.d.u.f */
/* loaded from: classes.dex */
public final class C2986f extends AbstractC2989i {
    @Override // p063c.p120j.p197d.p201u.AbstractC2989i
    /* renamed from: c */
    public C2982b mo16646c(C2982b c2982b, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return mo16645d(c2982b, i, i2, C2991k.m16637b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // p063c.p120j.p197d.p201u.AbstractC2989i
    /* renamed from: d */
    public C2982b mo16645d(C2982b c2982b, int i, int i2, C2991k c2991k) {
        if (i <= 0 || i2 <= 0) {
            throw C2964j.m16756a();
        }
        C2982b c2982b2 = new C2982b(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            c2991k.m16633f(fArr);
            AbstractC2989i.m16648a(c2982b, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (c2982b.m16682d((int) fArr[i6], (int) fArr[i6 + 1])) {
                        c2982b2.m16674l(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C2964j.m16756a();
                }
            }
        }
        return c2982b2;
    }
}
