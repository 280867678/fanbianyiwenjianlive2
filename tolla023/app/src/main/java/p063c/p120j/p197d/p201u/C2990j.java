package p063c.p120j.p197d.p201u;

import java.lang.reflect.Array;
import p063c.p120j.p197d.AbstractC2956b;
import p063c.p120j.p197d.AbstractC2962h;

/* renamed from: c.j.d.u.j */
/* loaded from: classes.dex */
public final class C2990j extends C2988h {

    /* renamed from: e */
    private C2982b f12560e;

    public C2990j(AbstractC2962h abstractC2962h) {
        super(abstractC2962h);
    }

    /* renamed from: i */
    private static int[][] m16642i(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = 8;
        int i6 = i4 - 8;
        int i7 = i3 - 8;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i2, i);
        int i8 = 0;
        while (i8 < i2) {
            int i9 = i8 << 3;
            if (i9 > i6) {
                i9 = i6;
            }
            int i10 = 0;
            while (i10 < i) {
                int i11 = i10 << 3;
                if (i11 > i7) {
                    i11 = i7;
                }
                int i12 = (i9 * i3) + i11;
                int i13 = 255;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i14 < i5) {
                    int i17 = i16;
                    int i18 = 0;
                    while (i18 < i5) {
                        int i19 = bArr[i12 + i18] & 255;
                        i15 += i19;
                        if (i19 < i13) {
                            i13 = i19;
                        }
                        if (i19 > i17) {
                            i17 = i19;
                        }
                        i18++;
                        i5 = 8;
                    }
                    if (i17 - i13 <= 24) {
                        i14++;
                        i12 += i3;
                        i16 = i17;
                        i5 = 8;
                    }
                    while (true) {
                        i14++;
                        i12 += i3;
                        if (i14 < 8) {
                            int i20 = 0;
                            for (int i21 = 8; i20 < i21; i21 = 8) {
                                i15 += bArr[i12 + i20] & 255;
                                i20++;
                            }
                        }
                    }
                    i14++;
                    i12 += i3;
                    i16 = i17;
                    i5 = 8;
                }
                int i22 = i15 >> 6;
                if (i16 - i13 <= 24) {
                    i22 = i13 / 2;
                    if (i8 > 0 && i10 > 0) {
                        int i23 = i8 - 1;
                        int i24 = i10 - 1;
                        int i25 = ((iArr[i23][i10] + (iArr[i8][i24] * 2)) + iArr[i23][i24]) / 4;
                        if (i13 < i25) {
                            i22 = i25;
                        }
                        iArr[i8][i10] = i22;
                        i10++;
                        i5 = 8;
                    }
                }
                iArr[i8][i10] = i22;
                i10++;
                i5 = 8;
            }
            i8++;
            i5 = 8;
        }
        return iArr;
    }

    /* renamed from: j */
    private static void m16641j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, C2982b c2982b) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int m16640k = m16640k(i7, 2, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int m16640k2 = m16640k(i10, 2, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[m16640k + i14];
                    i13 += iArr2[m16640k2 - 2] + iArr2[m16640k2 - 1] + iArr2[m16640k2] + iArr2[m16640k2 + 1] + iArr2[m16640k2 + 2];
                }
                m16639l(bArr, i12, i9, i13 / 25, i3, c2982b);
            }
        }
    }

    /* renamed from: k */
    private static int m16640k(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: l */
    private static void m16639l(byte[] bArr, int i, int i2, int i3, int i4, C2982b c2982b) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    c2982b.m16674l(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // p063c.p120j.p197d.p201u.C2988h, p063c.p120j.p197d.AbstractC2956b
    /* renamed from: a */
    public AbstractC2956b mo16644a(AbstractC2962h abstractC2962h) {
        return new C2990j(abstractC2962h);
    }

    @Override // p063c.p120j.p197d.p201u.C2988h, p063c.p120j.p197d.AbstractC2956b
    /* renamed from: b */
    public C2982b mo16643b() {
        C2982b mo16643b;
        C2982b c2982b = this.f12560e;
        if (c2982b != null) {
            return c2982b;
        }
        AbstractC2962h m16774e = m16774e();
        int m16762d = m16774e.m16762d();
        int m16763a = m16774e.m16763a();
        if (m16762d < 40 || m16763a < 40) {
            mo16643b = super.mo16643b();
        } else {
            byte[] mo16754b = m16774e.mo16754b();
            int i = m16762d >> 3;
            if ((m16762d & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = m16763a >> 3;
            if ((m16763a & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] m16642i = m16642i(mo16754b, i2, i4, m16762d, m16763a);
            mo16643b = new C2982b(m16762d, m16763a);
            m16641j(mo16754b, i2, i4, m16762d, m16763a, m16642i, mo16643b);
        }
        this.f12560e = mo16643b;
        return this.f12560e;
    }
}
