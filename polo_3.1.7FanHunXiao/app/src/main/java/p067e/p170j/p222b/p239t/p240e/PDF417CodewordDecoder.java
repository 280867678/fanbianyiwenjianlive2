package p067e.p170j.p222b.p239t.p240e;

import java.lang.reflect.Array;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p239t.PDF417Common;

/* renamed from: e.j.b.t.e.h */
/* loaded from: classes.dex */
public final class PDF417CodewordDecoder {

    /* renamed from: a */
    public static final float[][] f16932a = (float[][]) Array.newInstance(float.class, PDF417Common.f16902b.length, 8);

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = PDF417Common.f16902b;
            if (i2 < iArr.length) {
                int i3 = iArr[i2];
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
                    f16932a[i2][(8 - i6) - 1] = f / 17.0f;
                    i6++;
                    i4 = i;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static int m5373a(int[] iArr) {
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

    /* renamed from: b */
    public static int m5372b(int[] iArr) {
        int a = MathUtils.m5767a(iArr);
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
            float[][] fArr2 = f16932a;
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
                i2 = PDF417Common.f16902b[i3];
                f = f2;
            }
            i3++;
        }
    }

    /* renamed from: c */
    public static int m5371c(int[] iArr) {
        int a = m5373a(iArr);
        if (PDF417Common.m5452a(a) == -1) {
            return -1;
        }
        return a;
    }

    /* renamed from: d */
    public static int m5370d(int[] iArr) {
        int c = m5371c(m5369e(iArr));
        return c != -1 ? c : m5372b(iArr);
    }

    /* renamed from: e */
    public static int[] m5369e(int[] iArr) {
        float a = MathUtils.m5767a(iArr);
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
}
