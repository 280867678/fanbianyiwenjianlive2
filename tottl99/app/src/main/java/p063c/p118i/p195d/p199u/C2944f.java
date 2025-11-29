package p063c.p118i.p195d.p199u;

import p063c.p118i.p195d.C2922j;

/* renamed from: c.i.d.u.f */
/* loaded from: classes.dex */
public final class C2944f extends AbstractC2947i {
    @Override // p063c.p118i.p195d.p199u.AbstractC2947i
    /* renamed from: c */
    public C2940b mo10222c(C2940b c2940b, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return mo10223d(c2940b, i, i2, C2949k.m14089b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // p063c.p118i.p195d.p199u.AbstractC2947i
    /* renamed from: d */
    public C2940b mo10223d(C2940b c2940b, int i, int i2, C2949k c2949k) {
        if (i <= 0 || i2 <= 0) {
            throw C2922j.m13963a();
        }
        C2940b c2940b2 = new C2940b(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            c2949k.mo10228f(fArr);
            AbstractC2947i.m14079a(c2940b, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (c2940b.mo10189d((int) fArr[i6], (int) fArr[i6 + 1])) {
                        c2940b2.mo10199m(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C2922j.m13963a();
                }
            }
        }
        return c2940b2;
    }
}
