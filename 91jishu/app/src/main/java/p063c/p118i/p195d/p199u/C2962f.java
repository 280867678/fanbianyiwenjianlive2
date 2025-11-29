package p063c.p118i.p195d.p199u;

import p063c.p118i.p195d.C2940j;

/* renamed from: c.i.d.u.f */
/* loaded from: classes.dex */
public final class C2962f extends AbstractC2965i {
    @Override // p063c.p118i.p195d.p199u.AbstractC2965i
    /* renamed from: c */
    public C2958b mo15639c(C2958b c2958b, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return mo15638d(c2958b, i, i2, C2967k.m15630b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // p063c.p118i.p195d.p199u.AbstractC2965i
    /* renamed from: d */
    public C2958b mo15638d(C2958b c2958b, int i, int i2, C2967k c2967k) {
        if (i <= 0 || i2 <= 0) {
            throw C2940j.m15749a();
        }
        C2958b c2958b2 = new C2958b(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            c2967k.m15626f(fArr);
            AbstractC2965i.m15641a(c2958b, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (c2958b.m15675d((int) fArr[i6], (int) fArr[i6 + 1])) {
                        c2958b2.m15667m(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C2940j.m15749a();
                }
            }
        }
        return c2958b2;
    }
}
