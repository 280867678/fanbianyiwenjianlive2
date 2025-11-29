package com.google.zxing.pdf417.p239a;

import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.pdf417.PDF417Common;
import java.lang.reflect.Array;

/* renamed from: com.google.zxing.pdf417.a.i */
/* loaded from: classes.dex */
final class PDF417CodewordDecoder {

    /* renamed from: a */
    private static final float[][] f24340a = (float[][]) Array.newInstance(float.class, PDF417Common.f24260h.length, 8);

    static {
        int i;
        for (int i2 = 0; i2 < PDF417Common.f24260h.length; i2++) {
            int i3 = PDF417Common.f24260h[i2];
            int i4 = i3 & 1;
            int i5 = i3;
            int i6 = 0;
            while (i6 < 8) {
                float f = 0.0f;
                while (true) {
                    i = i5 & 1;
                    if (i == i4) {
                        f += 1.0f;
                        i5 >>= 1;
                    }
                }
                f24340a[i2][(8 - i6) - 1] = f / 17.0f;
                i6++;
                i4 = i;
            }
        }
    }

    private PDF417CodewordDecoder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12569a(int[] iArr) {
        int c = m12567c(m12568b(iArr));
        return c != -1 ? c : m12565e(iArr);
    }

    /* renamed from: b */
    private static int[] m12568b(int[] iArr) {
        float a = C4266a.m13113a(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (a / 34.0f) + ((i3 * a) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }

    /* renamed from: c */
    private static int m12567c(int[] iArr) {
        int d = m12566d(iArr);
        if (PDF417Common.m12662a(d) == -1) {
            return -1;
        }
        return d;
    }

    /* renamed from: d */
    private static int m12566d(int[] iArr) {
        long j = 0;
        int i = 0;
        while (i < iArr.length) {
            long j2 = j;
            for (int i2 = 0; i2 < iArr[i]; i2++) {
                int i3 = 1;
                long j3 = j2 << 1;
                if (i % 2 != 0) {
                    i3 = 0;
                }
                j2 = j3 | i3;
            }
            i++;
            j = j2;
        }
        return (int) j;
    }

    /* renamed from: e */
    private static int m12565e(int[] iArr) {
        int a = C4266a.m13113a(iArr);
        float[] fArr = new float[8];
        if (a > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / a;
            }
        }
        int i2 = -1;
        int i3 = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            float[][] fArr2 = f24340a;
            if (i3 >= fArr2.length) {
                return i2;
            }
            float[] fArr3 = fArr2[i3];
            float f2 = 0.0f;
            for (int i4 = 0; i4 < 8; i4++) {
                float f3 = fArr3[i4] - fArr[i4];
                f2 += f3 * f3;
                if (f2 >= f) {
                    break;
                }
            }
            if (f2 < f) {
                i2 = PDF417Common.f24260h[i3];
                f = f2;
            }
            i3++;
        }
    }
}
