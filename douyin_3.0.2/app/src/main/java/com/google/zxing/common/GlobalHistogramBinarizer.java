package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* renamed from: com.google.zxing.common.g */
/* loaded from: classes.dex */
public class GlobalHistogramBinarizer extends Binarizer {

    /* renamed from: a */
    private static final int f23886a = 5;

    /* renamed from: b */
    private static final int f23887b = 3;

    /* renamed from: c */
    private static final int f23888c = 32;

    /* renamed from: d */
    private static final byte[] f23889d = new byte[0];

    /* renamed from: e */
    private byte[] f23890e = f23889d;

    /* renamed from: f */
    private final int[] f23891f = new int[32];

    public GlobalHistogramBinarizer(LuminanceSource eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.Binarizer
    /* renamed from: a */
    public BitArray mo13061a(int i, BitArray aVar) throws NotFoundException {
        LuminanceSource a = m13420a();
        int g = a.m12691g();
        if (aVar == null || aVar.m13137a() < g) {
            aVar = new BitArray(g);
        } else {
            aVar.m13126c();
        }
        m13062a(g);
        byte[] a2 = a.mo12680a(i, this.f23890e);
        int[] iArr = this.f23891f;
        for (int i2 = 0; i2 < g; i2++) {
            int i3 = (a2[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int a3 = m13060a(iArr);
        if (g < 3) {
            for (int i4 = 0; i4 < g; i4++) {
                if ((a2[i4] & 255) < a3) {
                    aVar.m13129b(i4);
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
                    aVar.m13129b(i7);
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
    public BitMatrix mo13049b() throws NotFoundException {
        LuminanceSource a = m13420a();
        int g = a.m12691g();
        int h = a.m12690h();
        BitMatrix bVar = new BitMatrix(g, h);
        m13062a(g);
        int[] iArr = this.f23891f;
        for (int i = 1; i < 5; i++) {
            byte[] a2 = a.mo12680a((h * i) / 5, this.f23890e);
            int i2 = (g << 2) / 5;
            for (int i3 = g / 5; i3 < i2; i3++) {
                int i4 = (a2[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a3 = m13060a(iArr);
        byte[] a4 = a.mo12682a();
        for (int i5 = 0; i5 < h; i5++) {
            int i6 = i5 * g;
            for (int i7 = 0; i7 < g; i7++) {
                if ((a4[i6 + i7] & 255) < a3) {
                    bVar.m13096b(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.zxing.Binarizer
    /* renamed from: a */
    public Binarizer mo13053a(LuminanceSource eVar) {
        return new GlobalHistogramBinarizer(eVar);
    }

    /* renamed from: a */
    private void m13062a(int i) {
        if (this.f23890e.length < i) {
            this.f23890e = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f23891f[i2] = 0;
        }
    }

    /* renamed from: a */
    private static int m13060a(int[] iArr) throws NotFoundException {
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
