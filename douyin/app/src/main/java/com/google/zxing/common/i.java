package com.google.zxing.common;

import com.google.zxing.NotFoundException;
import com.google.zxing.a;
import com.google.zxing.e;
import java.lang.reflect.Array;

/* compiled from: HybridBinarizer.java */
/* loaded from: classes.dex */
public final class i extends g {
    private static final int i = 3;
    private static final int j = 8;
    private static final int k = 7;
    private static final int l = 40;
    private static final int m = 24;
    private b h;

    public i(e eVar) {
        super(eVar);
    }

    private static int a(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    @Override // com.google.zxing.common.g, com.google.zxing.a
    public b a() throws NotFoundException {
        b bVar = this.h;
        if (bVar != null) {
            return bVar;
        }
        e c2 = c();
        int c3 = c2.c();
        int a2 = c2.a();
        if (c3 < 40 || a2 < 40) {
            this.h = super.a();
        } else {
            byte[] b2 = c2.b();
            int i2 = c3 >> 3;
            if ((c3 & 7) != 0) {
                i2++;
            }
            int i3 = a2 >> 3;
            if ((a2 & 7) != 0) {
                i3++;
            }
            int[][] a3 = a(b2, i2, i3, c3, a2);
            b bVar2 = new b(c3, a2);
            a(b2, i2, i3, c3, a2, a3, bVar2);
            this.h = bVar2;
        }
        return this.h;
    }

    @Override // com.google.zxing.common.g, com.google.zxing.a
    public a a(e eVar) {
        return new i(eVar);
    }

    private static void a(byte[] bArr, int i2, int i3, int i4, int i5, int[][] iArr, b bVar) {
        int i6 = i5 - 8;
        int i7 = i4 - 8;
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = i8 << 3;
            int i10 = i9 > i6 ? i6 : i9;
            int a2 = a(i8, 2, i3 - 3);
            for (int i11 = 0; i11 < i2; i11++) {
                int i12 = i11 << 3;
                int i13 = i12 > i7 ? i7 : i12;
                int a3 = a(i11, 2, i2 - 3);
                int i14 = 0;
                for (int i15 = -2; i15 <= 2; i15++) {
                    int[] iArr2 = iArr[a2 + i15];
                    i14 += iArr2[a3 - 2] + iArr2[a3 - 1] + iArr2[a3] + iArr2[a3 + 1] + iArr2[a3 + 2];
                }
                a(bArr, i13, i10, i14 / 25, i4, bVar);
            }
        }
    }

    private static void a(byte[] bArr, int i2, int i3, int i4, int i5, b bVar) {
        int i6 = (i3 * i5) + i2;
        int i7 = 0;
        while (i7 < 8) {
            for (int i8 = 0; i8 < 8; i8++) {
                if ((bArr[i6 + i8] & 255) <= i4) {
                    bVar.c(i2 + i8, i3 + i7);
                }
            }
            i7++;
            i6 += i5;
        }
    }

    private static int[][] a(byte[] bArr, int i2, int i3, int i4, int i5) {
        int i6 = 8;
        int i7 = i5 - 8;
        int i8 = i4 - 8;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i3, i2);
        for (int i9 = 0; i9 < i3; i9++) {
            int i10 = i9 << 3;
            if (i10 > i7) {
                i10 = i7;
            }
            for (int i11 = 0; i11 < i2; i11++) {
                int i12 = i11 << 3;
                if (i12 > i8) {
                    i12 = i8;
                }
                int i13 = (i10 * i4) + i12;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 255;
                while (i14 < i6) {
                    i15 = i15;
                    int i18 = 0;
                    while (i18 < i6) {
                        int i19 = bArr[i13 + i18] & 255;
                        i15 += i19;
                        if (i19 < i17) {
                            i17 = i19;
                        }
                        if (i19 > i16) {
                            i16 = i19;
                        }
                        i18++;
                        i6 = 8;
                    }
                    if (i16 - i17 > 24) {
                        i14++;
                        i13 += i4;
                        i6 = 8;
                        while (i14 < 8) {
                            for (int i20 = 0; i20 < 8; i20++) {
                                i15 += bArr[i13 + i20] & 255;
                            }
                            i14++;
                            i13 += i4;
                        }
                    } else {
                        i6 = 8;
                    }
                    i14++;
                    i13 += i4;
                }
                int i21 = i15 >> 6;
                if (i16 - i17 <= 24) {
                    i21 = i17 / 2;
                    if (i9 > 0 && i11 > 0) {
                        int i22 = i9 - 1;
                        int i23 = i11 - 1;
                        int i24 = ((iArr[i22][i11] + (iArr[i9][i23] * 2)) + iArr[i22][i23]) / 4;
                        if (i17 < i24) {
                            i21 = i24;
                        }
                    }
                }
                iArr[i9][i11] = i21;
            }
        }
        return iArr;
    }
}
