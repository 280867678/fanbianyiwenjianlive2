package p063c.p120j.p197d.p213y.p214d;

import java.lang.reflect.Array;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p213y.C3066a;

/* renamed from: c.j.d.y.d.i */
/* loaded from: classes.dex */
final class C3079i {

    /* renamed from: a */
    private static final float[][] f12792a = (float[][]) Array.newInstance(float.class, C3066a.f12748b.length, 8);

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = C3066a.f12748b;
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
                    f12792a[i2][(8 - i5) - 1] = f / 17.0f;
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
    private static int m16286a(int[] iArr) {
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
    private static int m16285b(int[] iArr) {
        int m16628d = C2993a.m16628d(iArr);
        float[] fArr = new float[8];
        if (m16628d > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / m16628d;
            }
        }
        float f = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            float[][] fArr2 = f12792a;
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
                    i2 = C3066a.f12748b[i3];
                    f = f2;
                }
                i3++;
            } else {
                return i2;
            }
        }
    }

    /* renamed from: c */
    private static int m16284c(int[] iArr) {
        int m16286a = m16286a(iArr);
        if (C3066a.m16369a(m16286a) == -1) {
            return -1;
        }
        return m16286a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m16283d(int[] iArr) {
        int m16284c = m16284c(m16282e(iArr));
        return m16284c != -1 ? m16284c : m16285b(iArr);
    }

    /* renamed from: e */
    private static int[] m16282e(int[] iArr) {
        float m16628d = C2993a.m16628d(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (m16628d / 34.0f) + ((i3 * m16628d) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }
}
