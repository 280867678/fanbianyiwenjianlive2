package com.google.zxing.pdf417.decoder;

import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.pdf417.C7172a;
import java.lang.reflect.Array;

/* renamed from: com.google.zxing.pdf417.decoder.h */
/* loaded from: classes4.dex */
final class C7189h {

    /* renamed from: a */
    private static final float[][] f23716a = (float[][]) Array.newInstance(float.class, C7172a.f23615h.length, 8);

    static {
        int i;
        for (int i2 = 0; i2 < C7172a.f23615h.length; i2++) {
            int i3 = C7172a.f23615h[i2];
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
                f23716a[i2][(8 - i6) - 1] = f / 17.0f;
                i6++;
                i4 = i;
            }
        }
    }

    private C7189h() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m46220a(int[] iArr) {
        int c = m46218c(m46219b(iArr));
        return c != -1 ? c : m46216e(iArr);
    }

    /* renamed from: b */
    private static int[] m46219b(int[] iArr) {
        float a = C7058a.m46802a(iArr);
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
    private static int m46218c(int[] iArr) {
        int d = m46217d(iArr);
        if (C7172a.m46354a(d) == -1) {
            return -1;
        }
        return d;
    }

    /* renamed from: d */
    private static int m46217d(int[] iArr) {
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
    private static int m46216e(int[] iArr) {
        int a = C7058a.m46802a(iArr);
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
            float[][] fArr2 = f23716a;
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
                i2 = C7172a.f23615h[i3];
                f = f2;
            }
            i3++;
        }
    }
}
