package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* renamed from: com.google.zxing.common.i */
/* loaded from: classes2.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {

    /* renamed from: a */
    private static final int f25919a = 3;

    /* renamed from: b */
    private static final int f25920b = 8;

    /* renamed from: c */
    private static final int f25921c = 7;

    /* renamed from: d */
    private static final int f25922d = 40;

    /* renamed from: e */
    private static final int f25923e = 24;

    /* renamed from: f */
    private BitMatrix f25924f;

    /* renamed from: a */
    private static int m15639a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public HybridBinarizer(LuminanceSource eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    /* renamed from: b */
    public BitMatrix mo15634b() throws NotFoundException {
        BitMatrix bVar = this.f25924f;
        if (bVar != null) {
            return bVar;
        }
        LuminanceSource a = m16005a();
        int g = a.m15276g();
        int h = a.m15275h();
        if (g < 40 || h < 40) {
            this.f25924f = super.mo15634b();
        } else {
            byte[] a2 = a.mo15267a();
            int i = g >> 3;
            int i2 = (g & 7) != 0 ? i + 1 : i;
            int i3 = h >> 3;
            int i4 = (h & 7) != 0 ? i3 + 1 : i3;
            int[][] a3 = m15637a(a2, i2, i4, g, h);
            BitMatrix bVar2 = new BitMatrix(g, h);
            m15635a(a2, i2, i4, g, h, a3, bVar2);
            this.f25924f = bVar2;
        }
        return this.f25924f;
    }

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    /* renamed from: a */
    public Binarizer mo15638a(LuminanceSource eVar) {
        return new HybridBinarizer(eVar);
    }

    /* renamed from: a */
    private static void m15635a(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, BitMatrix bVar) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int a = m15639a(i7, 2, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int a2 = m15639a(i10, 2, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[a + i14];
                    i13 += iArr2[a2 - 2] + iArr2[a2 - 1] + iArr2[a2] + iArr2[a2 + 1] + iArr2[a2 + 2];
                }
                m15636a(bArr, i12, i9, i13 / 25, i3, bVar);
            }
        }
    }

    /* renamed from: a */
    private static void m15636a(byte[] bArr, int i, int i2, int i3, int i4, BitMatrix bVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    bVar.m15681b(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    /* renamed from: a */
    private static int[][] m15637a(byte[] bArr, int i, int i2, int i3, int i4) {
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
                        int i18 = bArr[i12 + i17] & 255;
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
                                i14 += bArr[i12 + i19] & 255;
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
