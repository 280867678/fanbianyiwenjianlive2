package com.google.zxing.common;

import com.google.zxing.AbstractC7000a;
import com.google.zxing.AbstractC7100e;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* renamed from: com.google.zxing.common.i */
/* loaded from: classes4.dex */
public final class C7068i extends C7066g {

    /* renamed from: a */
    private static final int f23247a = 3;

    /* renamed from: b */
    private static final int f23248b = 8;

    /* renamed from: c */
    private static final int f23249c = 7;

    /* renamed from: d */
    private static final int f23250d = 40;

    /* renamed from: e */
    private static final int f23251e = 24;

    /* renamed from: f */
    private C7061b f23252f;

    /* renamed from: a */
    private static int m46743a(int i, int i2) {
        if (i < 2) {
            return 2;
        }
        return i > i2 ? i2 : i;
    }

    public C7068i(AbstractC7100e eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.common.C7066g, com.google.zxing.AbstractC7000a
    /* renamed from: b */
    public C7061b mo46738b() throws NotFoundException {
        C7061b bVar = this.f23252f;
        if (bVar != null) {
            return bVar;
        }
        AbstractC7100e a = m47100a();
        int g = a.m46565g();
        int h = a.m46564h();
        if (g < 40 || h < 40) {
            this.f23252f = super.mo46738b();
        } else {
            byte[] a2 = a.mo22357a();
            int i = g >> 3;
            if ((g & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = h >> 3;
            if ((h & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] a3 = m46741a(a2, i2, i4, g, h);
            C7061b bVar2 = new C7061b(g, h);
            m46739a(a2, i2, i4, g, h, a3, bVar2);
            this.f23252f = bVar2;
        }
        return this.f23252f;
    }

    @Override // com.google.zxing.common.C7066g, com.google.zxing.AbstractC7000a
    /* renamed from: a */
    public AbstractC7000a mo46742a(AbstractC7100e eVar) {
        return new C7068i(eVar);
    }

    /* renamed from: a */
    private static void m46739a(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, C7061b bVar) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int a = m46743a(i7, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int a2 = m46743a(i10, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[a + i14];
                    i13 += iArr2[a2 - 2] + iArr2[a2 - 1] + iArr2[a2] + iArr2[a2 + 1] + iArr2[2 + a2];
                }
                m46740a(bArr, i12, i9, i13 / 25, i3, bVar);
            }
        }
    }

    /* renamed from: a */
    private static void m46740a(byte[] bArr, int i, int i2, int i3, int i4, C7061b bVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    bVar.m46785b(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    /* renamed from: a */
    private static int[][] m46741a(byte[] bArr, int i, int i2, int i3, int i4) {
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
                    int i17 = i14;
                    int i18 = 0;
                    while (i18 < i5) {
                        int i19 = bArr[i12 + i18] & 255;
                        i17 += i19;
                        if (i19 < i16) {
                            i16 = i19;
                        }
                        if (i19 > i15) {
                            i15 = i19;
                        }
                        i18++;
                        i5 = 8;
                    }
                    if (i15 - i16 > 24) {
                        i13++;
                        i12 += i3;
                        i5 = 8;
                        while (i13 < 8) {
                            for (int i20 = 0; i20 < 8; i20++) {
                                i17 += bArr[i12 + i20] & 255;
                            }
                            i13++;
                            i12 += i3;
                        }
                    } else {
                        i5 = 8;
                    }
                    i14 = i17;
                    i13++;
                    i12 += i3;
                }
                int i21 = i14 >> 6;
                if (i15 - i16 <= 24) {
                    i21 = i16 / 2;
                    if (i8 > 0 && i10 > 0) {
                        int i22 = i8 - 1;
                        int i23 = i10 - 1;
                        int i24 = ((iArr[i22][i10] + (iArr[i8][i23] * 2)) + iArr[i22][i23]) / 4;
                        if (i16 < i24) {
                            i21 = i24;
                        }
                    }
                }
                iArr[i8][i10] = i21;
            }
        }
        return iArr;
    }
}
