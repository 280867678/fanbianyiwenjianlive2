package p063c.p118i.p195d.p211y.p212d;

import java.lang.reflect.Array;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p211y.C3042a;

/* renamed from: c.i.d.y.d.i */
/* loaded from: classes.dex */
final class C3055i {

    /* renamed from: a */
    private static final float[][] f12764a = (float[][]) Array.newInstance(float.class, C3042a.f12720b.length, 8);

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = C3042a.f12720b;
            if (i2 < iArr.length) {
                int i3 = iArr[i2];
                int i4 = i3 & 1;
                int i5 = 0;
                while (i5 < 8) {
                    float f = 0.0f;
                    while (true) {
                        i = i3 & 1;
                        if (i == i4) {
                            f += 1.0f;
                            i3 >>= 1;
                        }
                    }
                    f12764a[i2][(8 - i5) - 1] = f / 17.0f;
                    i5++;
                    i4 = i;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private static int m15279a(int[] iArr) {
        long j = 0;
        for (int i = 0; i < iArr.length; i++) {
            for (int i2 = 0; i2 < iArr[i]; i2++) {
                int i3 = 1;
                long j2 = j << 1;
                if (i % 2 != 0) {
                    i3 = 0;
                }
                j = j2 | i3;
            }
        }
        return (int) j;
    }

    /* renamed from: b */
    private static int m15278b(int[] iArr) {
        int m15621d = C2969a.m15621d(iArr);
        float[] fArr = new float[8];
        if (m15621d > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / m15621d;
            }
        }
        float f = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            float[][] fArr2 = f12764a;
            if (i3 < fArr2.length) {
                float f2 = 0.0f;
                float[] fArr3 = fArr2[i3];
                for (int i4 = 0; i4 < 8; i4++) {
                    float f3 = fArr3[i4] - fArr[i4];
                    f2 += f3 * f3;
                    if (f2 >= f) {
                        break;
                    }
                }
                if (f2 < f) {
                    i2 = C3042a.f12720b[i3];
                    f = f2;
                }
                i3++;
            } else {
                return i2;
            }
        }
    }

    /* renamed from: c */
    private static int m15277c(int[] iArr) {
        int m15279a = m15279a(iArr);
        if (C3042a.m15362a(m15279a) == -1) {
            return -1;
        }
        return m15279a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m15276d(int[] iArr) {
        int m15277c = m15277c(m15275e(iArr));
        return m15277c != -1 ? m15277c : m15278b(iArr);
    }

    /* renamed from: e */
    private static int[] m15275e(int[] iArr) {
        float m15621d = C2969a.m15621d(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (m15621d / 34.0f) + ((i3 * m15621d) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }
}
