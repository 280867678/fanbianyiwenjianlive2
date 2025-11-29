package p063c.p118i.p195d.p211y.p212d;

import java.lang.reflect.Array;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p211y.C3024a;

/* renamed from: c.i.d.y.d.i */
/* loaded from: classes.dex */
final class C3037i {

    /* renamed from: a */
    private static final float[][] f12758a = (float[][]) Array.newInstance(float.class, C3024a.f12714b.length, 8);

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = C3024a.f12714b;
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
                    f12758a[i2][(8 - i5) - 1] = f / 17.0f;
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
    private static int m14480a(int[] iArr) {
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
    private static int m14481b(int[] iArr) {
        int m14099d = C2951a.m14099d(iArr);
        float[] fArr = new float[8];
        if (m14099d > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / m14099d;
            }
        }
        float f = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            float[][] fArr2 = f12758a;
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
                    i2 = C3024a.f12714b[i3];
                    f = f2;
                }
                i3++;
            } else {
                return i2;
            }
        }
    }

    /* renamed from: c */
    private static int m14482c(int[] iArr) {
        int m14480a = m14480a(iArr);
        if (C3024a.m14396a(m14480a) == -1) {
            return -1;
        }
        return m14480a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m14483d(int[] iArr) {
        int m14482c = m14482c(m14484e(iArr));
        return m14482c != -1 ? m14482c : m14481b(iArr);
    }

    /* renamed from: e */
    private static int[] m14484e(int[] iArr) {
        float m14099d = C2951a.m14099d(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (m14099d / 34.0f) + ((i3 * m14099d) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }
}
