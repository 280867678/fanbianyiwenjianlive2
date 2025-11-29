package p067e.p170j.p222b.p226o;

import com.flurry.android.Constants;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;
import p067e.p170j.p222b.LuminanceSource;

/* renamed from: e.j.b.o.i */
/* loaded from: classes.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {

    /* renamed from: e */
    public BitMatrix f16694e;

    public HybridBinarizer(LuminanceSource dVar) {
        super(dVar);
    }

    /* renamed from: a */
    public static int m5781a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    @Override // p067e.p170j.p222b.p226o.GlobalHistogramBinarizer, p067e.p170j.p222b.Binarizer
    /* renamed from: a */
    public BitMatrix mo5782a() throws NotFoundException {
        BitMatrix bVar = this.f16694e;
        if (bVar != null) {
            return bVar;
        }
        LuminanceSource c = m5936c();
        int c2 = c.m5925c();
        int a = c.m5926a();
        if (c2 < 40 || a < 40) {
            this.f16694e = super.mo5782a();
        } else {
            byte[] b = c.mo5917b();
            int i = c2 >> 3;
            if ((c2 & 7) != 0) {
                i++;
            }
            int i2 = a >> 3;
            if ((a & 7) != 0) {
                i2++;
            }
            int[][] a2 = m5780a(b, i, i2, c2, a);
            BitMatrix bVar2 = new BitMatrix(c2, a);
            m5778a(b, i, i2, c2, a, a2, bVar2);
            this.f16694e = bVar2;
        }
        return this.f16694e;
    }

    /* renamed from: a */
    public static void m5778a(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, BitMatrix bVar) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int a = m5781a(i7, 2, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int a2 = m5781a(i10, 2, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[a + i14];
                    i13 += iArr2[a2 - 2] + iArr2[a2 - 1] + iArr2[a2] + iArr2[a2 + 1] + iArr2[a2 + 2];
                }
                m5779a(bArr, i12, i9, i13 / 25, i3, bVar);
            }
        }
    }

    /* renamed from: a */
    public static void m5779a(byte[] bArr, int i, int i2, int i3, int i4, BitMatrix bVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    bVar.m5813c(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    /* renamed from: a */
    public static int[][] m5780a(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = 8;
        int i6 = i4 - 8;
        int i7 = i3 - 8;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i2, i);
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = i8 << 3;
            if (i9 > i6) {
                i9 = i6;
            }
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                if (i11 > i7) {
                    i11 = i7;
                }
                int i12 = (i9 * i3) + i11;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 255;
                while (i13 < i5) {
                    i14 = i14;
                    int i17 = 0;
                    while (i17 < i5) {
                        int i18 = bArr[i12 + i17] & Constants.UNKNOWN;
                        i14 += i18;
                        if (i18 < i16) {
                            i16 = i18;
                        }
                        if (i18 > i15) {
                            i15 = i18;
                        }
                        i17++;
                        i5 = 8;
                    }
                    if (i15 - i16 > 24) {
                        i13++;
                        i12 += i3;
                        i5 = 8;
                        while (i13 < 8) {
                            for (int i19 = 0; i19 < 8; i19++) {
                                i14 += bArr[i12 + i19] & Constants.UNKNOWN;
                            }
                            i13++;
                            i12 += i3;
                        }
                    } else {
                        i5 = 8;
                    }
                    i13++;
                    i12 += i3;
                }
                int i20 = i14 >> 6;
                if (i15 - i16 <= 24) {
                    i20 = i16 / 2;
                    if (i8 > 0 && i10 > 0) {
                        int i21 = i8 - 1;
                        int i22 = i10 - 1;
                        int i23 = ((iArr[i21][i10] + (iArr[i8][i22] * 2)) + iArr[i21][i22]) / 4;
                        if (i16 < i23) {
                            i20 = i23;
                        }
                    }
                }
                iArr[i8][i10] = i20;
            }
        }
        return iArr;
    }
}
