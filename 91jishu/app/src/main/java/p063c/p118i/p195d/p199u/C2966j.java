package p063c.p118i.p195d.p199u;

import java.lang.reflect.Array;
import p063c.p118i.p195d.AbstractC2932b;
import p063c.p118i.p195d.AbstractC2938h;

/* renamed from: c.i.d.u.j */
/* loaded from: classes.dex */
public final class C2966j extends C2964h {

    /* renamed from: e */
    private C2958b f12532e;

    public C2966j(AbstractC2938h abstractC2938h) {
        super(abstractC2938h);
    }

    /* renamed from: i */
    private static int[][] m15635i(byte[] bArr, int i, int i2, int i3, int i4) {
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
    private static void m15634j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, C2958b c2958b) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int m15633k = m15633k(i7, 2, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int m15633k2 = m15633k(i10, 2, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[m15633k + i14];
                    i13 += iArr2[m15633k2 - 2] + iArr2[m15633k2 - 1] + iArr2[m15633k2] + iArr2[m15633k2 + 1] + iArr2[m15633k2 + 2];
                }
                m15632l(bArr, i12, i9, i13 / 25, i3, c2958b);
            }
        }
    }

    /* renamed from: k */
    private static int m15633k(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: l */
    private static void m15632l(byte[] bArr, int i, int i2, int i3, int i4, C2958b c2958b) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    c2958b.m15667m(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // p063c.p118i.p195d.p199u.C2964h, p063c.p118i.p195d.AbstractC2932b
    /* renamed from: a */
    public AbstractC2932b mo15637a(AbstractC2938h abstractC2938h) {
        return new C2966j(abstractC2938h);
    }

    @Override // p063c.p118i.p195d.p199u.C2964h, p063c.p118i.p195d.AbstractC2932b
    /* renamed from: b */
    public C2958b mo15636b() {
        C2958b mo15636b;
        C2958b c2958b = this.f12532e;
        if (c2958b != null) {
            return c2958b;
        }
        AbstractC2938h m15767e = m15767e();
        int m15755d = m15767e.m15755d();
        int m15756a = m15767e.m15756a();
        if (m15755d < 40 || m15756a < 40) {
            mo15636b = super.mo15636b();
        } else {
            byte[] mo15747b = m15767e.mo15747b();
            int i = m15755d >> 3;
            if ((m15755d & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = m15756a >> 3;
            if ((m15756a & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] m15635i = m15635i(mo15747b, i2, i4, m15755d, m15756a);
            mo15636b = new C2958b(m15755d, m15756a);
            m15634j(mo15747b, i2, i4, m15755d, m15756a, m15635i, mo15636b);
        }
        this.f12532e = mo15636b;
        return this.f12532e;
    }
}
