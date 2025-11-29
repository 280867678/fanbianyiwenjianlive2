package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* loaded from: classes2.dex */
public class GlobalHistogramBinarizer extends Binarizer {

    /* renamed from: b */
    public static final byte[] f28207b = new byte[0];

    /* renamed from: c */
    public byte[] f28208c;

    /* renamed from: d */
    public final int[] f28209d;

    @Override // com.google.zxing.Binarizer
    /* renamed from: a */
    public BitMatrix mo15119a() throws NotFoundException {
        LuminanceSource b = m15153b();
        int c = b.m15150c();
        int a = b.m15151a();
        BitMatrix bitMatrix = new BitMatrix(c, a);
        m15121a(c);
        int[] iArr = this.f28209d;
        for (int i = 1; i < 5; i++) {
            byte[] a2 = b.mo15148a((a * i) / 5, this.f28208c);
            int i2 = (c * 4) / 5;
            for (int i3 = c / 5; i3 < i2; i3++) {
                int i4 = (a2[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a3 = m15120a(iArr);
        byte[] b2 = b.mo15147b();
        for (int i5 = 0; i5 < a; i5++) {
            int i6 = i5 * c;
            for (int i7 = 0; i7 < c; i7++) {
                if ((b2[i6 + i7] & 255) < a3) {
                    bitMatrix.m15124b(i7, i5);
                }
            }
        }
        return bitMatrix;
    }

    /* renamed from: a */
    public final void m15121a(int i) {
        if (this.f28208c.length < i) {
            this.f28208c = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f28209d[i2] = 0;
        }
    }

    /* renamed from: a */
    public static int m15120a(int[] iArr) throws NotFoundException {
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
            i5 = i3;
            i3 = i5;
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
        throw NotFoundException.m15149b();
    }
}
