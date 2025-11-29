package p063c.p118i.p195d.p199u;

import java.lang.reflect.Array;
import p063c.p118i.p195d.AbstractC2914b;
import p063c.p118i.p195d.AbstractC2920h;

/* renamed from: c.i.d.u.j */
/* loaded from: classes.dex */
public final class C2948j extends C2946h {

    /* renamed from: e */
    private C2940b f12526e;

    public C2948j(AbstractC2920h abstractC2920h) {
        super(abstractC2920h);
    }

    /* renamed from: i */
    private static int[][] m14083i(byte[] bArr, int i, int i2, int i3, int i4) {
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
    private static void m14084j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, C2940b c2940b) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int m14085k = m14085k(i7, 2, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int m14085k2 = m14085k(i10, 2, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[m14085k + i14];
                    i13 += iArr2[m14085k2 - 2] + iArr2[m14085k2 - 1] + iArr2[m14085k2] + iArr2[m14085k2 + 1] + iArr2[m14085k2 + 2];
                }
                m14086l(bArr, i12, i9, i13 / 25, i3, c2940b);
            }
        }
    }

    /* renamed from: k */
    private static int m14085k(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: l */
    private static void m14086l(byte[] bArr, int i, int i2, int i3, int i4, C2940b c2940b) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    c2940b.mo10199m(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // p063c.p118i.p195d.p199u.C2946h, p063c.p118i.p195d.AbstractC2914b
    /* renamed from: a */
    public AbstractC2914b mo10115a(AbstractC2920h abstractC2920h) {
        return new C2948j(abstractC2920h);
    }

    @Override // p063c.p118i.p195d.p199u.C2946h, p063c.p118i.p195d.AbstractC2914b
    /* renamed from: b */
    public C2940b mo10116b() {
        C2940b mo10116b;
        C2940b c2940b = this.f12526e;
        if (c2940b != null) {
            return c2940b;
        }
        AbstractC2920h mo10119e = mo10119e();
        int mo10132d = mo10119e.mo10132d();
        int mo10129a = mo10119e.mo10129a();
        if (mo10132d < 40 || mo10129a < 40) {
            mo10116b = super.mo10116b();
        } else {
            byte[] mo10130b = mo10119e.mo10130b();
            int i = mo10132d >> 3;
            if ((mo10132d & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = mo10129a >> 3;
            if ((mo10129a & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] m14083i = m14083i(mo10130b, i2, i4, mo10132d, mo10129a);
            mo10116b = new C2940b(mo10132d, mo10129a);
            m14084j(mo10130b, i2, i4, mo10132d, mo10129a, m14083i, mo10116b);
        }
        this.f12526e = mo10116b;
        return this.f12526e;
    }
}
