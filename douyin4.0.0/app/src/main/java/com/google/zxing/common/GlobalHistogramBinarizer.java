package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* renamed from: com.google.zxing.common.g */
/* loaded from: classes2.dex */
public class GlobalHistogramBinarizer extends Binarizer {

    /* renamed from: a */
    private static final int f25912a = 5;

    /* renamed from: b */
    private static final int f25913b = 3;

    /* renamed from: c */
    private static final int f25914c = 32;

    /* renamed from: d */
    private static final byte[] f25915d = new byte[0];

    /* renamed from: e */
    private byte[] f25916e = f25915d;

    /* renamed from: f */
    private final int[] f25917f = new int[32];

    public GlobalHistogramBinarizer(LuminanceSource eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.Binarizer
    /* renamed from: a */
    public BitArray mo15646a(int i, BitArray aVar) throws NotFoundException {
        LuminanceSource a = m16005a();
        int g = a.m15276g();
        if (aVar == null || aVar.m15722a() < g) {
            aVar = new BitArray(g);
        } else {
            aVar.m15711c();
        }
        m15647a(g);
        byte[] a2 = a.mo15265a(i, this.f25916e);
        int[] iArr = this.f25917f;
        for (int i2 = 0; i2 < g; i2++) {
            int i3 = (a2[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int a3 = m15645a(iArr);
        if (g < 3) {
            for (int i4 = 0; i4 < g; i4++) {
                if ((a2[i4] & 255) < a3) {
                    aVar.m15714b(i4);
                }
            }
        } else {
            int i5 = a2[0] & 255;
            int i6 = a2[1] & 255;
            int i7 = 1;
            while (i7 < g - 1) {
                int i8 = i7 + 1;
                int i9 = a2[i8] & 255;
                if ((((i6 << 2) - i5) - i9) / 2 < a3) {
                    aVar.m15714b(i7);
                }
                i5 = i6;
                i7 = i8;
                i6 = i9;
            }
        }
        return aVar;
    }

    @Override // com.google.zxing.Binarizer
    /* renamed from: b */
    public BitMatrix mo15634b() throws NotFoundException {
        LuminanceSource a = m16005a();
        int g = a.m15276g();
        int h = a.m15275h();
        BitMatrix bVar = new BitMatrix(g, h);
        m15647a(g);
        int[] iArr = this.f25917f;
        for (int i = 1; i < 5; i++) {
            byte[] a2 = a.mo15265a((h * i) / 5, this.f25916e);
            int i2 = (g << 2) / 5;
            for (int i3 = g / 5; i3 < i2; i3++) {
                int i4 = (a2[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a3 = m15645a(iArr);
        byte[] a4 = a.mo15267a();
        for (int i5 = 0; i5 < h; i5++) {
            int i6 = i5 * g;
            for (int i7 = 0; i7 < g; i7++) {
                if ((a4[i6 + i7] & 255) < a3) {
                    bVar.m15681b(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.zxing.Binarizer
    /* renamed from: a */
    public Binarizer mo15638a(LuminanceSource eVar) {
        return new GlobalHistogramBinarizer(eVar);
    }

    /* renamed from: a */
    private void m15647a(int i) {
        if (this.f25916e.length < i) {
            this.f25916e = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f25917f[i2] = 0;
        }
    }

    /* renamed from: a */
    private static int m15645a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 > i5) {
            i3 = i5;
            i5 = i3;
        }
        if (i5 - i3 > length / 16) {
            int i10 = i5 - 1;
            int i11 = i10;
            int i12 = -1;
            while (i10 > i3) {
                int i13 = i10 - i3;
                int i14 = i13 * i13 * (i5 - i10) * (i2 - iArr[i10]);
                if (i14 > i12) {
                    i11 = i10;
                    i12 = i14;
                }
                i10--;
            }
            return i11 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
